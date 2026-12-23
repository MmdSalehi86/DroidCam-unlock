package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes.dex */
public final class AppCompatDrawableManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final PorterDuff.Mode f1157EcrQTnpuWeUzy = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static AppCompatDrawableManager f1158ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ResourceManagerInternal f1159zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized AppCompatDrawableManager m1031EcrQTnpuWeUzy() {
        try {
            if (f1158ixm == null) {
                m1033puWeUzyhK();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1158ixm;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m1032lCixm(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        ResourceManagerInternal.m1367sNJMlCixm(drawable, tintInfo, iArr);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static synchronized void m1033puWeUzyhK() {
        if (f1158ixm == null) {
            AppCompatDrawableManager appCompatDrawableManager = new AppCompatDrawableManager();
            f1158ixm = appCompatDrawableManager;
            appCompatDrawableManager.f1159zyhKqkFVOX = ResourceManagerInternal.m1368puWeUzyhK();
            f1158ixm.f1159zyhKqkFVOX.m1376lCixm(new ResourceManagerInternal.ResourceManagerHooks() { // from class: androidx.appcompat.widget.AppCompatDrawableManager.1

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final int[] f1163zyhKqkFVOX = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public final int[] f1160EcrQTnpuWeUzy = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
                public final int[] f1162ixm = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                public final int[] f1161RSAaYb = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

                /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
                public final int[] f1165oBRSAaY = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

                /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
                public final int[] f1164jtfZsNJMlC = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public PorterDuff.Mode mo1040EcrQTnpuWeUzy(int i) {
                    if (i == R.drawable.abc_switch_thumb_material) {
                        return PorterDuff.Mode.MULTIPLY;
                    }
                    return null;
                }

                /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
                public final LayerDrawable m1041DjtfZs(ResourceManagerInternal resourceManagerInternal, Context context, int i) {
                    BitmapDrawable bitmapDrawable;
                    BitmapDrawable bitmapDrawable2;
                    BitmapDrawable bitmapDrawable3;
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
                    Drawable drawableM1374fZsNJMl = resourceManagerInternal.m1374fZsNJMl(context, R.drawable.abc_star_black_48dp);
                    Drawable drawableM1374fZsNJMl2 = resourceManagerInternal.m1374fZsNJMl(context, R.drawable.abc_star_half_black_48dp);
                    if ((drawableM1374fZsNJMl instanceof BitmapDrawable) && drawableM1374fZsNJMl.getIntrinsicWidth() == dimensionPixelSize && drawableM1374fZsNJMl.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable = (BitmapDrawable) drawableM1374fZsNJMl;
                        bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawableM1374fZsNJMl.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawableM1374fZsNJMl.draw(canvas);
                        bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                        bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                    }
                    bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
                    if ((drawableM1374fZsNJMl2 instanceof BitmapDrawable) && drawableM1374fZsNJMl2.getIntrinsicWidth() == dimensionPixelSize && drawableM1374fZsNJMl2.getIntrinsicHeight() == dimensionPixelSize) {
                        bitmapDrawable3 = (BitmapDrawable) drawableM1374fZsNJMl2;
                    } else {
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        drawableM1374fZsNJMl2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                        drawableM1374fZsNJMl2.draw(canvas2);
                        bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
                    }
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
                    layerDrawable.setId(0, android.R.id.background);
                    layerDrawable.setId(1, android.R.id.secondaryProgress);
                    layerDrawable.setId(2, android.R.id.progress);
                    return layerDrawable;
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                public ColorStateList mo1042RSAaYb(Context context, int i) {
                    if (i == R.drawable.abc_edit_text_material) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_edittext);
                    }
                    if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_switch_track);
                    }
                    if (i == R.drawable.abc_switch_thumb_material) {
                        return m1049YbLdHgwGPDjtfZsN(context);
                    }
                    if (i == R.drawable.abc_btn_default_mtrl_shape) {
                        return m1043fZsNJMl(context);
                    }
                    if (i == R.drawable.abc_btn_borderless_material) {
                        return m1051qkFVOXoBRSAaY(context);
                    }
                    if (i == R.drawable.abc_btn_colored_material) {
                        return m1044lCixm(context);
                    }
                    if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_spinner);
                    }
                    if (m1050jtfZsNJMlC(this.f1160EcrQTnpuWeUzy, i)) {
                        return ThemeUtils.m1515oBRSAaY(context, R.attr.colorControlNormal);
                    }
                    if (m1050jtfZsNJMlC(this.f1165oBRSAaY, i)) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_default);
                    }
                    if (m1050jtfZsNJMlC(this.f1164jtfZsNJMlC, i)) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_btn_checkable);
                    }
                    if (i == R.drawable.abc_seekbar_thumb_material) {
                        return AppCompatResources.m559zyhKqkFVOX(context, R.color.abc_tint_seek_thumb);
                    }
                    return null;
                }

                /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
                public final ColorStateList m1043fZsNJMl(Context context) {
                    return m1047puWeUzyhK(context, ThemeUtils.m1512ixm(context, R.attr.colorButtonNormal));
                }

                /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
                public final ColorStateList m1044lCixm(Context context) {
                    return m1047puWeUzyhK(context, ThemeUtils.m1512ixm(context, R.attr.colorAccent));
                }

                /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
                public final void m1045qkFVOXoB(Drawable drawable, int i, PorterDuff.Mode mode) {
                    Drawable drawableMutate = drawable.mutate();
                    if (mode == null) {
                        mode = AppCompatDrawableManager.f1157EcrQTnpuWeUzy;
                    }
                    drawableMutate.setColorFilter(AppCompatDrawableManager.m1035oBRSAaY(i, mode));
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
                public Drawable mo1046ixm(ResourceManagerInternal resourceManagerInternal, Context context, int i) {
                    if (i == R.drawable.abc_cab_background_top_material) {
                        return new LayerDrawable(new Drawable[]{resourceManagerInternal.m1374fZsNJMl(context, R.drawable.abc_cab_background_internal_bg), resourceManagerInternal.m1374fZsNJMl(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
                    }
                    if (i == R.drawable.abc_ratingbar_material) {
                        return m1041DjtfZs(resourceManagerInternal, context, R.dimen.abc_star_big);
                    }
                    if (i == R.drawable.abc_ratingbar_indicator_material) {
                        return m1041DjtfZs(resourceManagerInternal, context, R.dimen.abc_star_medium);
                    }
                    if (i == R.drawable.abc_ratingbar_small_material) {
                        return m1041DjtfZs(resourceManagerInternal, context, R.dimen.abc_star_small);
                    }
                    return null;
                }

                /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
                public final ColorStateList m1047puWeUzyhK(Context context, int i) {
                    int iM1512ixm = ThemeUtils.m1512ixm(context, R.attr.colorControlHighlight);
                    return new ColorStateList(new int[][]{ThemeUtils.f1671EcrQTnpuWeUzy, ThemeUtils.f1680oBRSAaY, ThemeUtils.f1675ixm, ThemeUtils.f1674lCixm}, new int[]{ThemeUtils.m1510EcrQTnpuWeUzy(context, R.attr.colorButtonNormal), ColorUtils.m4236qkFVOXoBRSAaY(iM1512ixm, i), ColorUtils.m4236qkFVOXoBRSAaY(iM1512ixm, i), i});
                }

                /* JADX WARN: Code duplicated, block: B:23:0x0050  */
                /* JADX WARN: Code duplicated, block: B:25:0x0061  */
                /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public boolean mo1048zyhKqkFVOX(Context context, int i, Drawable drawable) {
                    int i2;
                    boolean z;
                    int iRound;
                    Drawable drawableMutate;
                    PorterDuff.Mode mode = AppCompatDrawableManager.f1157EcrQTnpuWeUzy;
                    if (!m1050jtfZsNJMlC(this.f1163zyhKqkFVOX, i)) {
                        if (m1050jtfZsNJMlC(this.f1162ixm, i)) {
                            i2 = R.attr.colorControlActivated;
                        } else {
                            if (m1050jtfZsNJMlC(this.f1161RSAaYb, i)) {
                                mode = PorterDuff.Mode.MULTIPLY;
                            } else {
                                if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                                    iRound = Math.round(40.8f);
                                    i2 = 16842800;
                                    mode = mode;
                                } else if (i != R.drawable.abc_dialog_material_background) {
                                    i2 = 0;
                                    z = false;
                                    iRound = -1;
                                }
                                z = true;
                            }
                            mode = mode;
                            iRound = -1;
                            i2 = 16842801;
                            z = true;
                        }
                        if (z) {
                            return false;
                        }
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(AppCompatDrawableManager.m1035oBRSAaY(ThemeUtils.m1512ixm(context, i2), mode));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        return true;
                    }
                    i2 = R.attr.colorControlNormal;
                    z = true;
                    iRound = -1;
                    if (z) {
                        return false;
                    }
                    drawableMutate = drawable.mutate();
                    drawableMutate.setColorFilter(AppCompatDrawableManager.m1035oBRSAaY(ThemeUtils.m1512ixm(context, i2), mode));
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                    return true;
                }

                /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
                public final ColorStateList m1049YbLdHgwGPDjtfZsN(Context context) {
                    int[][] iArr = new int[3][];
                    int[] iArr2 = new int[3];
                    int i = R.attr.colorSwitchThumbNormal;
                    ColorStateList colorStateListM1515oBRSAaY = ThemeUtils.m1515oBRSAaY(context, i);
                    if (colorStateListM1515oBRSAaY == null || !colorStateListM1515oBRSAaY.isStateful()) {
                        iArr[0] = ThemeUtils.f1671EcrQTnpuWeUzy;
                        iArr2[0] = ThemeUtils.m1510EcrQTnpuWeUzy(context, i);
                        iArr[1] = ThemeUtils.f1678jtfZsNJMlC;
                        iArr2[1] = ThemeUtils.m1512ixm(context, R.attr.colorControlActivated);
                        iArr[2] = ThemeUtils.f1674lCixm;
                        iArr2[2] = ThemeUtils.m1512ixm(context, i);
                    } else {
                        int[] iArr3 = ThemeUtils.f1671EcrQTnpuWeUzy;
                        iArr[0] = iArr3;
                        iArr2[0] = colorStateListM1515oBRSAaY.getColorForState(iArr3, 0);
                        iArr[1] = ThemeUtils.f1678jtfZsNJMlC;
                        iArr2[1] = ThemeUtils.m1512ixm(context, R.attr.colorControlActivated);
                        iArr[2] = ThemeUtils.f1674lCixm;
                        iArr2[2] = colorStateListM1515oBRSAaY.getDefaultColor();
                    }
                    return new ColorStateList(iArr, iArr2);
                }

                /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
                public final boolean m1050jtfZsNJMlC(int[] iArr, int i) {
                    for (int i2 : iArr) {
                        if (i2 == i) {
                            return true;
                        }
                    }
                    return false;
                }

                /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
                public final ColorStateList m1051qkFVOXoBRSAaY(Context context) {
                    return m1047puWeUzyhK(context, 0);
                }

                @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
                public boolean mo1052oBRSAaY(Context context, int i, Drawable drawable) {
                    if (i == R.drawable.abc_seekbar_track_material) {
                        LayerDrawable layerDrawable = (LayerDrawable) drawable;
                        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int i2 = R.attr.colorControlNormal;
                        m1045qkFVOXoB(drawableFindDrawableByLayerId, ThemeUtils.m1512ixm(context, i2), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                        m1045qkFVOXoB(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ThemeUtils.m1512ixm(context, i2), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                        m1045qkFVOXoB(layerDrawable.findDrawableByLayerId(android.R.id.progress), ThemeUtils.m1512ixm(context, R.attr.colorControlActivated), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                        return true;
                    }
                    if (i != R.drawable.abc_ratingbar_material && i != R.drawable.abc_ratingbar_indicator_material && i != R.drawable.abc_ratingbar_small_material) {
                        return false;
                    }
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                    m1045qkFVOXoB(layerDrawable2.findDrawableByLayerId(android.R.id.background), ThemeUtils.m1510EcrQTnpuWeUzy(context, R.attr.colorControlNormal), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                    Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress);
                    int i3 = R.attr.colorControlActivated;
                    m1045qkFVOXoB(drawableFindDrawableByLayerId2, ThemeUtils.m1512ixm(context, i3), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                    m1045qkFVOXoB(layerDrawable2.findDrawableByLayerId(android.R.id.progress), ThemeUtils.m1512ixm(context, i3), AppCompatDrawableManager.f1157EcrQTnpuWeUzy);
                    return true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static synchronized PorterDuffColorFilter m1035oBRSAaY(int i, PorterDuff.Mode mode) {
        return ResourceManagerInternal.m1365DjtfZs(i, mode);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public synchronized Drawable m1036RSAaYb(Context context, int i, boolean z) {
        return this.f1159zyhKqkFVOX.m1383YbLdHgwGPDjtfZsN(context, i, z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized Drawable m1037ixm(Context context, int i) {
        return this.f1159zyhKqkFVOX.m1374fZsNJMl(context, i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public synchronized ColorStateList m1038jtfZsNJMlC(Context context, int i) {
        return this.f1159zyhKqkFVOX.m1379qkFVOXoB(context, i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized void m1039qkFVOXoBRSAaY(Context context) {
        this.f1159zyhKqkFVOX.m1377DjtfZsNJMl(context);
    }
}
