package com.projekiyamet.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Laboratuvar Günlüğü: her sağ tıkta hikayenin bir sonraki sayfasını gösterir. */
public class LabJournalItem extends Item {

    private static final String[] PAGES = {
        "3 Mart. Kurum bu sabah yeni bütçeyi onayladı. \"Kapı Projesi\" resmen başlıyor. Dışarıya enerji araştırması diyoruz. Öyle değil.",
        "Deney 14. Ölçümler imkansız. Oda soğurken cihazlar ısınıyor. Duvarın öbür tarafında bir şey var. Bize bakıyor.",
        "Deney 22. Kapı açıldı. Sadece bir an, ama yetti. Kobay fare bir daha aynı fare olmadı. Gözleri kırmızıydı ve bizi tanıdı.",
        "Gece nöbetçisi Murat artık konuşmuyor. Alnında yanık gibi bir işaret var. Kendi kendine bir şeye \"evet\" deyip duruyor.",
        "Gümüş ve haç onları durduruyor. Eski kitaplar doğruymuş. Haçı yanından ayırma. Ama hepsi için işe yaramıyor, büyüklerinin önce zayıflaması gerek.",
        "Kapıyı kapatamıyoruz. Kapattıkça daha geniş açılıyor. Her gün daha güçlüler. Her gün daha yakınlar.",
        "Bunu bulan kişi: kaçma. Kaçacak yer kalmadı. Yeraltındaki ana laboratuvara in. Kapının kaynağı orada. Eğer hâlâ insansan, acele et."
    };

    public LabJournalItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            int page = stack.getOrCreateTag().getInt("Page") % PAGES.length;
            player.sendSystemMessage(Component.literal(
                    "\u00a77[Günlük " + (page + 1) + "/" + PAGES.length + "]\n\u00a7f" + PAGES[page]));
            stack.getOrCreateTag().putInt("Page", page + 1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
