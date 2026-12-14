package com.checkout.components.ui.model;

import Dj.a;
import P4.y;
import W9.b;
import W9.i;
import W9.j;
import W9.k;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.talabat.R;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b \b\u0087\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eBW\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cj\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006+"}, d2 = {"Lcom/checkout/components/ui/model/CardScheme;", "", "", "", "cvvLength", "", "LW9/k;", "patterns", "numberSeparatorPattern", "lengths", "imageId", "", "cvvRequired", "<init>", "(Ljava/lang/String;ILjava/util/Set;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Z)V", "Ljava/util/Set;", "getCvvLength", "()Ljava/util/Set;", "Ljava/util/List;", "getPatterns$ui_standardRelease", "()Ljava/util/List;", "getNumberSeparatorPattern", "getLengths", "Ljava/lang/Integer;", "getImageId", "()Ljava/lang/Integer;", "Z", "getCvvRequired", "()Z", "Companion", "W9/b", "MADA", "VISA", "MASTERCARD", "AMERICAN_EXPRESS", "DINERS_CLUB", "DISCOVER", "JCB", "UNION_PAY", "JAYWAN", "MAESTRO", "CARTES_BANCAIRES", GrsBaseInfo.CountryCodeSource.UNKNOWN, "ui_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardScheme {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CardScheme[] $VALUES;
    public static final CardScheme AMERICAN_EXPRESS;
    public static final CardScheme CARTES_BANCAIRES;
    public static final b Companion;
    public static final CardScheme DINERS_CLUB;
    public static final CardScheme DISCOVER;
    public static final CardScheme JAYWAN;
    public static final CardScheme JCB;
    public static final CardScheme MADA;
    public static final CardScheme MAESTRO;
    public static final CardScheme MASTERCARD;
    public static final CardScheme UNION_PAY;
    public static final CardScheme UNKNOWN;
    public static final CardScheme VISA;
    private static final Set<CardScheme> dualScheme;
    private final Set<Integer> cvvLength;
    private final boolean cvvRequired;
    private final Integer imageId;
    private final List<Integer> lengths;
    private final List<Integer> numberSeparatorPattern;
    private final List<k> patterns;

    private static final /* synthetic */ CardScheme[] $values() {
        return new CardScheme[]{MADA, VISA, MASTERCARD, AMERICAN_EXPRESS, DINERS_CLUB, DISCOVER, JCB, UNION_PAY, JAYWAN, MAESTRO, CARTES_BANCAIRES, UNKNOWN};
    }

    static {
        CardScheme cardScheme = new CardScheme("MADA", 0, o.i(3), CollectionsKt.listOf(new i(400861), new i(401757), new i(403024), new i(406136), new i(406996), new i(407197), new i(407395), new i(409201), new i(412565), new i(410621), new i(410685), new i(417633), new i(419593), new i(420132), new i(421141), new i(426897), new i(428331), new i(431361), new i(432328), new i(434107), new i(439954), new i(440533), new i(440647), new i(440795), new i(445564), new i(446393), new i(446404), new i(446672), new i(455036), new i(455708), new i(457865), new i(457997), new i(458456), new i(462220), new i(474491), new i(484783), new i(493428), new i(504300), new i(506968), new i(508160), new i(513213), new i(520058), new i(521076), new i(524130), new i(524514), new i(529415), new i(529741), new i(530060), new i(530906), new i(531095), new i(531196), new i(532013), new i(535825), new i(535989), new i(536023), new i(537767), new i(539931), new i(543085), new i(543357), new i(549760), new i(554180), new i(557606), new i(558563), new i(558848), new i(585265), new i(589005), new i(589206), new i(604906), new i(605141), new i(636120), new j(428671, 428673), new j(468540, 468543), new j(483010, 483012), new j(486094, 486096), new j(489317, 489319), new j(588845, 588851), new j(588982, 588983), new j(422817, 422819), new j(968201, 968211)), CollectionsKt.listOf(4, 8, 12), o.h(16), 2131230894, true);
        MADA = cardScheme;
        VISA = new CardScheme("VISA", 1, o.i(3), o.h(new i(4)), CollectionsKt.listOf(4, 8, 12, 16), CollectionsKt.listOf(13, 16, 18, 19), 2131230898, false, 32, null);
        MASTERCARD = new CardScheme("MASTERCARD", 2, o.i(3), CollectionsKt.listOf(new j(51, 55), new j(222, 229), new j(23, 26), new j(270, 271), new i(2720)), CollectionsKt.listOf(4, 8, 12), o.h(16), 2131230896, false, 32, null);
        AMERICAN_EXPRESS = new CardScheme("AMERICAN_EXPRESS", 3, o.i(4), CollectionsKt.listOf(new i(34), new i(37)), CollectionsKt.listOf(4, 10), o.h(15), 2131230888, false, 32, null);
        DINERS_CLUB = new CardScheme("DINERS_CLUB", 4, o.i(3), CollectionsKt.listOf(new i(30), new i(36), new i(38), new i(39), new j(300, 305), new j(380, 389), new j(360, 369)), CollectionsKt.listOf(4, 10), CollectionsKt.listOf(14, 16, 19), Integer.valueOf(R.drawable.cko_ic_scheme_diners), false, 32, null);
        DISCOVER = new CardScheme("DISCOVER", 5, o.i(3), CollectionsKt.listOf(new i(6011), new i(65), new i(601174), new j(601177, 601179), new j(601186, 601199), new j(644000, 659999), new j(601100, 601109), new j(601120, 601149), new j(644, 649)), CollectionsKt.listOf(4, 8, 12), CollectionsKt.listOf(16, 19), Integer.valueOf(R.drawable.cko_ic_scheme_discover), false, 32, null);
        JCB = new CardScheme("JCB", 6, o.i(3), CollectionsKt.listOf(new i(2131), new i(1800), new j(3528, 3589)), CollectionsKt.listOf(4, 8, 12), CollectionsKt.listOf(16, 17, 18, 19), Integer.valueOf(R.drawable.cko_ic_scheme_jcb), false, 32, null);
        UNION_PAY = new CardScheme("UNION_PAY", 7, o.i(3), CollectionsKt.listOf(new i(620), new i(622018), new i(6270), new i(6272), new i(6276), new i(6291), new i(6292), new i(810), new j(8110, 8131), new j(8132, 8151), new j(8152, 8163), new j(8164, 8171), new j(62100, 62182), new j(62184, 62187), new j(62185, 62197), new j(62200, 62205), new j(622010, 622999), new j(627700, 627779), new j(627781, 627799), new j(6282, 6289), new j(62207, 62209), new j(623, 626)), CollectionsKt.listOf(4, 8, 12), CollectionsKt.listOf(14, 15, 16, 17, 18, 19), Integer.valueOf(R.drawable.cko_ic_scheme_union_pay), false, 32, null);
        CardScheme cardScheme2 = new CardScheme("JAYWAN", 8, o.i(3), CollectionsKt.listOf(new i(66900937), new i(66901000), new i(66901052), new i(66901076), new i(66901087), new i(97845003), new j(66900900, 66900901), new j(66900903, 66900905), new j(66900907, 66900931), new j(66900939, 66900940), new j(66900950, 66900957), new j(66900959, 66900960), new j(66900962, 66900964), new j(66900966, 66900974), new j(66900979, 66900987), new j(66900991, 66900998), new j(66901056, 66901057), new j(66901071, 66901073), new j(66901078, 66901085)), CollectionsKt.listOf(4, 8, 12), o.h(16), Integer.valueOf(R.drawable.cko_ic_scheme_jaywan), true);
        JAYWAN = cardScheme2;
        MAESTRO = new CardScheme("MAESTRO", 9, o.i(3), CollectionsKt.listOf(new i(493698), new j(56, 59), new i(63), new i(67), new i(6), new j(500000, 504174), new j(504176, 506698), new j(506779, 508999)), CollectionsKt.listOf(4, 8, 12), CollectionsKt.listOf(12, 13, 14, 15, 16, 17, 18, 19), 2131230895, false, 32, null);
        CARTES_BANCAIRES = new CardScheme("CARTES_BANCAIRES", 10, ArraysKt.o0(new Integer[]{3, 4}), CollectionsKt.emptyList(), CollectionsKt.listOf(4, 8, 12, 16), CollectionsKt.listOf(13, 16, 18, 19), 2131230889, false, 32, null);
        UNKNOWN = new CardScheme(GrsBaseInfo.CountryCodeSource.UNKNOWN, 11, ArraysKt.o0(new Integer[]{3, 4}), CollectionsKt.emptyList(), CollectionsKt.listOf(4, 8, 12, 16), CollectionsKt.listOf(13, 16, 18, 19), null, false, 48, null);
        CardScheme[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
        Companion = new b();
        dualScheme = ArraysKt.o0(new CardScheme[]{cardScheme, cardScheme2});
    }

    private CardScheme(String str, int i10, Set set, List list, List list2, List list3, Integer num, boolean z5) {
        this.cvvLength = set;
        this.patterns = list;
        this.numberSeparatorPattern = list2;
        this.lengths = list3;
        this.imageId = num;
        this.cvvRequired = z5;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static CardScheme valueOf(String str) {
        return (CardScheme) Enum.valueOf(CardScheme.class, str);
    }

    public static CardScheme[] values() {
        return (CardScheme[]) $VALUES.clone();
    }

    public final Set<Integer> getCvvLength() {
        return this.cvvLength;
    }

    public final boolean getCvvRequired() {
        return this.cvvRequired;
    }

    public final Integer getImageId() {
        return this.imageId;
    }

    public final List<Integer> getLengths() {
        return this.lengths;
    }

    public final List<Integer> getNumberSeparatorPattern() {
        return this.numberSeparatorPattern;
    }

    public final List<k> getPatterns$ui_standardRelease() {
        return this.patterns;
    }

    public /* synthetic */ CardScheme(String str, int i10, Set set, List list, List list2, List list3, Integer num, boolean z5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, set, list, list2, list3, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? false : z5);
    }
}
