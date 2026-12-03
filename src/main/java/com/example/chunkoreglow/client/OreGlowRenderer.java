package com.example.chunkoreglow.client;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

import java.util.HashSet;
import java.util.Set;

public class OreGlowRenderer {

    private static final Set<Block> ORE_BLOCKS = new HashSet<>();

    static {
        // Overworld
        ORE_BLOCKS.add(Blocks.COAL_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_COAL_ORE);
        ORE_BLOCKS.add(Blocks.IRON_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_IRON_ORE);
        ORE_BLOCKS.add(Blocks.COPPER_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_COPPER_ORE);
        ORE_BLOCKS.add(Blocks.GOLD_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_GOLD_ORE);
        ORE_BLOCKS.add(Blocks.REDSTONE_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_REDSTONE_ORE);
        ORE_BLOCKS.add(Blocks.EMERALD_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_EMERALD_ORE);
        ORE_BLOCKS.add(Blocks.LAPIS_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_LAPIS_ORE);
        ORE_BLOCKS.add(Blocks.DIAMOND_ORE);
        ORE_BLOCKS.add(Blocks.DEEPSLATE_DIAMOND_ORE);

        // Nether
        ORE_BLOCKS.add(Blocks.NETHER_GOLD_ORE);
        ORE_BLOCKS.add(Blocks.NETHER_QUARTZ_ORE);
        ORE_BLOCKS.add(Blocks.ANCIENT_DEBRIS);
    }

    public static void render(WorldRenderContext context) {
        if (!ChunkOreGlowClient.glowEnabled) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;

        World world = client.world;
        BlockPos playerPos = client.player.getBlockPos();
        ChunkPos chunkPos = new ChunkPos(playerPos);
        WorldChunk chunk = world.getChunk(chunkPos.x, chunkPos.z);

        if (chunk == null) return;

        MatrixStack matrices = context.matrixStack();
        VertexConsumerProvider consumers = context.consumers();
        Camera camera = context.camera();

        // Camera position for relative rendering
        double camX = camera.getPos().x;
        double camY = camera.getPos().y;
        double camZ = camera.getPos().z;

        // Scan the current chunk (16x16 area, full height)
        int startX = chunkPos.getStartX();
        int startZ = chunkPos.getStartZ();
        int endX = chunkPos.getEndX();
        int endZ = chunkPos.getEndZ();

        // Limit height scan around player for performance (optional, can be full -64 to 320)
        int minY = Math.max(world.getBottomY(), playerPos.getY() - 64);
        int maxY = Math.min(world.getTopY(), playerPos.getY() + 64);

        VertexConsumer lines = consumers.getBuffer(RenderLayer.getLines());

        matrices.push();
        matrices.translate(-camX, -camY, -camZ);

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        for (int x = startX; x <= endX; x++) {
            for (int z = startZ; z <= endZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    Block block = world.getBlockState(pos).getBlock();

                    if (ORE_BLOCKS.contains(block)) {
                        // Color based on ore type (approximate glowing colors)
                        float r, g, b, a = 0.9f;

                        if (block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE) {
                            r = 0.3f; g = 0.9f; b = 1.0f; // Cyan
                        } else if (block == Blocks.EMERALD_ORE || block == Blocks.DEEPSLATE_EMERALD_ORE) {
                            r = 0.2f; g = 1.0f; b = 0.3f; // Green
                        } else if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE || block == Blocks.NETHER_GOLD_ORE) {
                            r = 1.0f; g = 0.85f; b = 0.2f; // Gold
                        } else if (block == Blocks.IRON_ORE || block == Blocks.DEEPSLATE_IRON_ORE) {
                            r = 0.9f; g = 0.9f; b = 0.9f; // White/Silver
                        } else if (block == Blocks.REDSTONE_ORE || block == Blocks.DEEPSLATE_REDSTONE_ORE) {
                            r = 1.0f; g = 0.2f; b = 0.2f; // Red
                        } else if (block == Blocks.LAPIS_ORE || block == Blocks.DEEPSLATE_LAPIS_ORE) {
                            r = 0.2f; g = 0.4f; b = 1.0f; // Blue
                        } else if (block == Blocks.COPPER_ORE || block == Blocks.DEEPSLATE_COPPER_ORE) {
                            r = 1.0f; g = 0.6f; b = 0.3f; // Orange
                        } else if (block == Blocks.ANCIENT_DEBRIS) {
                            r = 0.6f; g = 0.4f; b = 0.3f; // Brown
                        } else if (block == Blocks.NETHER_QUARTZ_ORE) {
                            r = 1.0f; g = 1.0f; b = 0.95f; // White
                        } else {
                            // Coal
                            r = 0.4f; g = 0.4f; b = 0.45f;
                        }

                        drawBoxOutline(matrix, lines, pos, r, g, b, a);
                    }
                }
            }
        }

        matrices.pop();
    }

    private static void drawBoxOutline(Matrix4f matrix, VertexConsumer consumer, BlockPos pos, float r, float g, float b, float a) {
        float x1 = pos.getX();
        float y1 = pos.getY();
        float z1 = pos.getZ();
        float x2 = x1 + 1.0f;
        float y2 = y1 + 1.0f;
        float z2 = z1 + 1.0f;

        // Bottom face
        line(matrix, consumer, x1, y1, z1, x2, y1, z1, r, g, b, a);
        line(matrix, consumer, x2, y1, z1, x2, y1, z2, r, g, b, a);
        line(matrix, consumer, x2, y1, z2, x1, y1, z2, r, g, b, a);
        line(matrix, consumer, x1, y1, z2, x1, y1, z1, r, g, b, a);

        // Top face
        line(matrix, consumer, x1, y2, z1, x2, y2, z1, r, g, b, a);
        line(matrix, consumer, x2, y2, z1, x2, y2, z2, r, g, b, a);
        line(matrix, consumer, x2, y2, z2, x1, y2, z2, r, g, b, a);
        line(matrix, consumer, x1, y2, z2, x1, y2, z1, r, g, b, a);

        // Vertical edges
        line(matrix, consumer, x1, y1, z1, x1, y2, z1, r, g, b, a);
        line(matrix, consumer, x2, y1, z1, x2, y2, z1, r, g, b, a);
        line(matrix, consumer, x2, y1, z2, x2, y2, z2, r, g, b, a);
        line(matrix, consumer, x1, y1, z2, x1, y2, z2, r, g, b, a);
    }

    private static void line(Matrix4f matrix, VertexConsumer consumer, float x1, float y1, float z1, float x2, float y2, float z2, float r, float g, float b, float a) {
        consumer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0).next();
        consumer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0).next();
    }
}
