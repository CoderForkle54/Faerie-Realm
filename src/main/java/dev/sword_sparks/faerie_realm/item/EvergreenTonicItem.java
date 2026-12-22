package dev.sword_sparks.faerie_realm.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import dev.sword_sparks.faerie_realm.registry.FaerieRealmModEffects;

import javax.annotation.Nullable;
import java.util.List;

public class EvergreenTonicItem extends Item {

    // Vanilla potions take 32 ticks (1.6 s) to drink
    private static final int DRINK_DURATION_TICKS = 32;

    private final int durationTicks;
    private final int amplifier;

    public EvergreenTonicItem(Properties properties, int durationTicks, int amplifier) {
        super(properties);
        this.durationTicks = durationTicks;
        this.amplifier = amplifier;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return DRINK_DURATION_TICKS;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (livingEntity instanceof Player player) {
            if (!level.isClientSide) {
                player.addEffect(new MobEffectInstance(
                        FaerieRealmModEffects.EVERGREEN_HEAL.get(),
                        this.durationTicks, this.amplifier));
            }
            player.awardStat(Stats.ITEM_USED.get(this));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }
        return stack;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
        List<Component> tooltip, TooltipFlag flag) {
    MobEffectInstance effect = new MobEffectInstance(
            FaerieRealmModEffects.EVERGREEN_HEAL.get(), this.durationTicks, this.amplifier);

    Component name = Component.translatable("potion.withAmplifier",
            FaerieRealmModEffects.EVERGREEN_HEAL.get().getDisplayName(),
            Component.translatable("potion.potency." + this.amplifier));

    tooltip.add(Component.translatable("potion.withDuration",
                    name, MobEffectUtil.formatDuration(effect, 1.0F))
            .withStyle(ChatFormatting.GRAY));

    super.appendHoverText(stack, level, tooltip, flag);
}
}