package dev.sword_sparks.faerie_realm.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import dev.sword_sparks.faerie_realm.registry.FaerieRealmModEffects;

import javax.annotation.Nullable;
import java.util.List;

public class EvergreenTonicItem extends Item {

    private final int durationTicks;
    private final int amplifier;

    public EvergreenTonicItem(Properties properties, int durationTicks, int amplifier) {
        super(properties);
        this.durationTicks = durationTicks;
        this.amplifier = amplifier;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            player.addEffect(new MobEffectInstance(
                    FaerieRealmModEffects.EVERGREEN_HEAL.get(), this.durationTicks, this.amplifier));
            player.getCooldowns().addCooldown(this, 40);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        level.playSound(null, player.position().x, player.position().y, player.position().z,
                SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 0.8F, 1.0F);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        int seconds = this.durationTicks / 20;
        tooltip.add(Component.translatable("tooltip.faerie_realm.evergreen_tonic.tier",
                seconds, romanLevel()));
        super.appendHoverText(stack, level, tooltip, flag);
    }

    private String romanLevel() {
        return switch (this.amplifier) {
            case 0 -> "I";
            case 1 -> "II";
            case 2 -> "III";
            default -> String.valueOf(this.amplifier + 1);
        };
    }
}