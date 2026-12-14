package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Color;
import android.hardware.SensorManager;
import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0001\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/fO27287;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class fO27287 {

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f28068b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f28069c;

    /* renamed from: d, reason: collision with root package name */
    public static int f28070d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28071e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f28072f = null;

    /* renamed from: g, reason: collision with root package name */
    public static final int f28073g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f28074h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final int f28075i = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f28076a;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/h0;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/h0;"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.fO27287$2, reason: invalid class name */
    public static final class AnonymousClass2 extends Lambda implements Function0<InterfaceC1949h0> {

        /* renamed from: e, reason: collision with root package name */
        public static int f28077e;

        /* renamed from: f, reason: collision with root package name */
        public static int f28078f;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ G6.d f28080d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(G6.d dVar) {
            super(0);
            this.f28080d = dVar;
        }

        public static int setPivotYN16904() {
            int i10 = f28077e;
            int i11 = i10 % 6797907;
            f28077e = i10 + 1;
            if (i11 != 0) {
                return f28078f;
            }
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            f28078f = freeMemory;
            return freeMemory;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1949h0 invoke() {
            int i10 = fO27287.f28071e + 19;
            fO27287.f28070d = i10 % 128;
            int i11 = i10 % 2;
            fO27287 fo27287 = fO27287.this;
            if (i11 != 0) {
                Context context = fo27287.f28076a;
                throw null;
            }
            Context context2 = fo27287.f28076a;
            G6.d dVar = this.f28080d;
            getRightG17489 getrightg17489 = new getRightG17489(context2, CollectionsKt.h0(kotlin.collections.o.h((String) dVar.f5562c), (List) dVar.f5563d), (String) dVar.f5561b, false, (List) dVar.f5564e, false, dVar.f5560a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -128, 1048575, null);
            String str = getrightg17489.f28147k;
            String str2 = getrightg17489.f28138b;
            List list = getrightg17489.f28137a;
            List list2 = getrightg17489.f28140d;
            String str3 = getrightg17489.f28145i;
            C2003t1 c2003t1 = getrightg17489.n;
            C2007u1 c2007u1 = new C2007u1(c2003t1, c2003t1, true);
            InterfaceC2017x interfaceC2017x = getrightg17489.f28146j;
            C1960j1 c1960j1 = new C1960j1(interfaceC2017x, c2007u1, null, null);
            boolean z5 = getrightg17489.f28139c;
            try {
                Object[] objArr = {new yY18494(c1960j1, z5), list, str2, str, str3, Boolean.valueOf(z5), list2};
                Object D8871 = uH18377.D8871(2021864650);
                if (D8871 == null) {
                    D8871 = uH18377.setPivotYN16904(ExpandableListView.getPackedPositionGroup(0L) + 60, 201 - Color.red(0), (char) View.getDefaultSize(0, 0), -1489463777, false, null, new Class[]{iA15411.class, List.class, String.class, String.class, String.class, Boolean.TYPE, List.class});
                }
                Object newInstance = ((Constructor) D8871).newInstance(objArr);
                D1 d12 = new D1(new W1());
                ContentResolver contentResolver = getrightg17489.f28144h;
                V0 v02 = new V0(contentResolver);
                W w6 = new W();
                sB6055 sb6055 = new sB6055(contentResolver);
                W2.o oVar = new W2.o(22, getrightg17489.f28143g);
                SensorManager sensorManager = getrightg17489.f28142f;
                C1932d3 c1932d3 = getrightg17489.f28151q;
                E e10 = new E(oVar, new Ve.a(18, sensorManager, c1932d3, false), new W2.o(23, getrightg17489.f28141e), getrightg17489.f28145i, getrightg17489.f28149o, getrightg17489.f28150p, d12, v02, w6, sb6055, c1932d3, getrightg17489.f28153s, getrightg17489.f28154t, getrightg17489.u, getrightg17489.f28155v, getrightg17489.f28156w, getrightg17489.f28157x, getrightg17489.f28159z, getrightg17489.f28126B, getrightg17489.f28127C, getrightg17489.f28129E, getrightg17489.f28130F, getrightg17489.f28131G, getrightg17489.f28132H, getrightg17489.f28158y, getrightg17489.f28133I, getrightg17489.f28134J, getrightg17489.f28135K, getrightg17489.f28136L);
                Object[] objArr2 = {new C1960j1(interfaceC2017x, null, null, null), new rP23717(getrightg17489.f28148l, str2, str, getrightg17489.m)};
                Object D88712 = uH18377.D8871(-1848062409);
                if (D88712 == null) {
                    D88712 = uH18377.setPivotYN16904(74 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 66 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) ((-16777216) - Color.rgb(0, 0, 0)), 1315138786, false, null, new Class[]{bz.class, rP23717.class});
                }
                Object newInstance2 = ((Constructor) D88712).newInstance(objArr2);
                Object[] objArr3 = {c2003t1};
                Object e11 = am.e(1663347981);
                if (e11 == null) {
                    e11 = am.c((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2951), Color.rgb(0, 0, 0) + 16777268, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1210, 1792500907, null, new Class[]{cd.class});
                }
                return new M3(newInstance, e10, new X(newInstance2, getrightg17489.f28125A, new C1947g3((cj) ((Constructor) e11).newInstance(objArr3)), getrightg17489.f28151q, getrightg17489.f28152r), getrightg17489.f28146j, getrightg17489.f28126B);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
    }

    static {
        e();
        d();
        f28070d = 0;
        f28071e = 1;
        char[] cArr = new char[2156];
        ByteBuffer.wrap("$ïFWáC\fo¯#Ê\u0018u\u001d\u0090\t3<^-ù×dÂ\u0087Ì\"ÈMëè\u0099\u000b\u0094¶\u0091Ñ³|º\u009eO9p¤QÇebi\u008d\u0018(\u000bÑý³E\u0014Qù}Z1?\n\u0080\u000fe\u001bÆ.«?\fÅ\u0091ÐrÞ×Ú¸è\u001d\u0086þ\u0092C\u0094$\u009b\u0089¿k^ÌOQS2s\u0097~\u0007·e\u000fÂ\u001b/7\u008c{é@VE³Q\u0010d}uÚ\u008fG\u009a¤\u0094\u0001\u0090n¡ËÜ(Æ\u0095Ø\u00adQÏþhá\u0085Ô&\u009dC¬ü£\u0019¿º\u0093×\u0099peí \u000e}«FÄXa'\u0082(?4X\u001bõ\u001f\u0017Ý°ó-ýNßëÂ\u0004 ¡¢Â¦\u001e\u001e|§Û£6\u008b\u0095ÒðêOäªº\tÙdÈÃ ^0\u007f\n\u001d³º·W\u009fôÆ\u0091é.þËíh\u0093\u0005Þ¢)?;Ü1K\\)ó\u008eñcÉÀÞ¥¾\u001a¥ÿù\\¹1¾\u0096@\u000bmèaMA\"}\u0087/d7Ù1\u007f\n\u001d²º¢W\u0088ô\u0088\u0091µ.¹ËãhÍ\u0005Û¢2?:Ü'y\u001d²ÈÐ&wr\u009a\u00019\u0019\\jã|\u00061¥PÈTo ò¹\u0011±´\u0084Û\u0094~Ø\u009dä üGØêì\b\"¯;2+Q^ä\u0084\u0086j!>ÌMoU\n&µ0P}ó\u001c\u009e\u00189ì¤õGýâÈ\u008dØ(\u0094Ë¨v°\u0011\u0094¼ ^nùwdg\u0007\u00113 Q\u008fö\u0090\u001b¥¸·ÝÕbÐ\u0087\u0085$ûIíî\u0013sQ\u0090\u000751Z'ÿ\\\u001c]¡\u0002Æjki\u0082¢àZGAªw\tcl\u0007\u007fy\u001d\u0097\u007f\n\u001d¥ººW\u008fô\u009d\u0091ÿ.úË¯hß\u0005Ç¢5?{Ü/y\u0017\u0016\u0002³mPCíK\u008a\u001e'BÅ¼b§ÿ²\u009cÝ9\u008eÖñså\u0010ð\u00adÃJÍç3\u007f\n\u001d¥ººW\u008fô\u009d\u0091ÿ.úË¯hß\u0005Ç¢5?{Ü/y\u0017\u0016\u0002³mPCíK\u008a\u001e'\\Å«b¥ÿ·êi\u0088Æ/ÙÂìaþ\u0004\u009c»\u0099^Ìý²\u0090¤7Zª\u0018INìx\u0083n&\u0015Å\u0013x\b\u001f%²\u0019P÷÷ÙjÖ\tü¬þCÓæ\u009b\u0085\u0088,\u0010N¨é¼\u0004\u0090§ÜÂî}è\u0098÷;ÒVÓñ4l+\u008f(*\u001c|9\u001e×¹\u0083Tð÷ò\u0092\u009d-\u0095È\u008aký\u0006¨¡Z<Iß[È\u0080ªx\riàDCG&\u007f\u00992|.ß\u0002\u007f\n\u001d¦º±W\u0093ô\u008a\u0091µ.ñËéhÑ\u0005Ë¢(?-Ü2y\u0006\u0016\n³uPf\u007fK\u001d³º®W\u0089ô\u009a\u0091ü\u007fW\u001d¹ºíW\u008cô\u009b\u0091õ.óËõhÞ\u0005Ú¢u?9Ü y\u001c\u0016\u001a³~Ptíe\u008aG'YÅ«b¯ÿµ\u0000\u008bbzÅd(Lß\u0002½ä\u001aæ÷ØT×1¾\u008e´kùÈ\u0099¥\u0080\u0002\u007f\u009f-|tÙA¶\u0016\u0013+ð'M3*\u0011\u0087\u001ce Âú_à<Ò\u0099\u0094v¯Ó½°¸\r\u0083êªGo$o\u0081g\u001e~ûFX.50\u0092\to\u0005Ì\u0005ªï\u0007ë\u007fU\u001d³º±W\u008fô\u0080\u0091é.ãË®hÎ\u0005×¢(?zÜ#y\u0016\u0016A³|Ppíd\u008aF'KÅ÷b\u00adÿ·\u009c\u00859ÃÖøsê\u0010ï\u00adÔJýç8\u00848!0¾)[\u0015øy\u0095g2^ÏXlR-zO\u009cè\u009e\u0005 ¦¯ÃÆ|Ì\u0099\u0081:áWøð\u0007mU\u008e\f+9DnáS\u0002_¿KØiud\u0097Ø0\u0097\u00ad\u0087Îñk¡\u0084À!Í-fO\u0080è\u0082\u0005¼¦³ÃÚ|Ð\u0099\u009d:ýWäð\u001bmI\u008e\u0010+%DráO\u0002C¿WØuux\u0097Ä0\u008b\u00ad\u009bÎík²\u0084Ì!Û\u007fU\u001d³º±W\u008fô\u0080\u0091é.ãË®hÎ\u0005×¢(?zÜ#y\u0016\u0016A³|Ppíd\u008aF'KÅ÷b¸ÿ¨\u009cÞ9\u0080Öýsè\u007fU\u001d³º±W\u008fô\u0080\u0091é.ãË®hÎ\u0005×¢(?zÜ#y\u0016\u0016A³|Ppíd\u008aF'KÅ÷b¸ÿ¨\u009cÞ9\u0080Öðsèg£\u0005D¢\\Otìj\u0089\f\u007f\n\u001d¦º±W\u0093ô\u008a\u0091µ.úËïhÙ\u0005Û¢7?1Ü2yæ\u001b\u0001¼\u0019Q1ò;\u0097Z(GÍFn|\u007f\n\u001d¥ººW\u008fô\u009d\u0091ÿ.úË¯hÛ\u0005Ü¢:?9Ü$y\u0005\u0016\u0000³jP~í)\u008aD'EÅ·b®ÿ¨\u009c\u00879\u009eÖ³sø\u0010ý\u00adÂJÖç:\u0084%!\u001a¾\u0005[\u0006øn\u0095\u007f2_ÏEl\u000e\n·§¯D\u0089\u007f\n\u001d º¦W\u0092ô\u008d\u0091õ.åË¯hÑ\u0005Ç¢9?bÜuy]\u0016\u0007³oP:íg\u008aF'HÅ°b¥ÿé\u009c\u00809\u009fÖ÷sæ\u0010å\u00adÃJÛçq\u0084?!,¾\u0018[\u0007øs\u0095~2IÏ\u0019lS\n²\u007f\n\u001d º¦W\u0092ô\u008d\u0091õ.åË¯hÑ\u0005Ç¢9?bÜuy]\u0016\u0007³oP:ín\u008aD'OÅ¶b§ÿ·\u009c\u009f9\u009eÖûsù\u0010ª\u00adÆJËç1\u0084,!*¾\u0001[\u0010ø2\u0095z2U8ÎZaý~\u0010K³YÖ;i>\u008ck/\u0015B\u0003åýx¦\u009b±>\u0099QÈô°\u0017¾ª·Í\u0093`·\u0082|%g¸gÛX~v\u009134!W4ê\u0010\r\u0014 ýÃífâù×\u001c\u008a¿»Ò½u\u008e\u0088Ý+\u0097Mv\u007f\n\u001d³º·W\u009fôÆ\u0091ó.ùËéhÉ\u0005\u0081¢2?:Ü(y\u0006\u0016A³{Pyíi\u008aF'HÅªb¯ÿµ\u009c\u00869\u0084Öýsî\u0010ª\u00adÃJÁ\b#jòÍì Ä\u0083Åæ´Y¢¼¨\u001f\u0093r\u0081ÓÒ±:\u0016*û\u0010X\u0004=o\u0082{\u007fF\u001d¾º±W\u0093ô\u0084\u0091ó.âËí\u007fW\u001d¹ºíW\u008cô\u009b\u0091õ.óËõhÞ\u0005Ú¢u?0Ü$y\u0004\u0016\u0006³{Pp9\u008f[hüp\u0011X²\r×ph;\u007fB\u001d³º\u00adW\u0099ô\u009b\u0091ó.ô\u0003Ùa(Æ6+\u0002\u0088\u0000íhRo·D\u0014^y\rÞö\u007fB\u001d³º\u00adW\u0099ô\u009b\u0091ó.ôËßhÅ\u0005\u0096¢m?\u000bÜwyFÛ$¹Ê\u001e\u009eóÿPè5\u0086\u008a\u0080o\u0086Ì\u00ad¡©\u0006\u0006\u009bJx]Ýe²y\u0017\u0007\u007fV\u001d²º¨u÷\u0017\f°\u0001]'þ?\u009bY$OÁE\u007fd\u001d¦º³WÜô»\u0091ï.ùËôhÔ\u0005Ã¢>?tÜ'y\u001d\u0016\u001d³8PVín\u008aA'CÅ´b¯\u007fd\u001d¸º§W\u008eô\u0086\u0091ó.óË hî\u0005ê¢\u0010?tÜ#y\u0007\u0016\u0006³tPaí&\u008aU'CÅ«bêÿ¿\u009cÈ9Û\u007fd\u001d¸º§W\u008eô\u0086\u0091ó.óË hî\u0005ê¢\u0010?tÜ#y\u0007\u0016\u0006³tPaí&\u008aU'CÅ«bêÿ¿\u009cÈ9ÛÖÁs½\u0010°\u007fW\u001d¹ºíW\u0094ô\u0088\u0091è.óË÷hÜ\u0005Ü¢>S½1F\u0096P{gØp½\f\u0002\u001bç\u0017è4\u008aÓ-ËÀãc¶\u0006Ë\u007fW\u001d·º\u00adW\u009fô\u0081\u0091ï?Ä]*ú~\u0017\u001f´\bÑfn`\u008bf(MEIâæ\u007f¥\u009c 9\u0080V\u0092óï\u007fW\u001d¹ºíW\u0097ô\u008c\u0091è.ùËåhÑ\u0005\u0080¢*?1Ü,y\u0007Þa\u007fW\u001d¹ºíW\u008fô\u008c\u0091ù.âËòhØ\u009eS\u007fW\u001d¹ºíW\u009eô\u009c\u0091ó.ûËäh\u0093\u0005Þ¢)?;Ü%y\u0007\u0016\f³l\u007fC\u001d£º¯W\u0090ô¶\u0091â.¯Ë¶&\u008aDdã0\u000eC\u00adAÈ.w&\u009291N\\\u0015ûïfç\u0085û ÊOÀêµ\tº´²Ó\u0080~\u00851ÒS#ô=\u0019\tº\u000bßc`d\u0085?&^KZì që\u0092¶7\u0087X\u0091ýí\u001e÷£ÿÄÀ\u007fB\u001d³º\u00adW\u0099ô\u009b\u0091ó.ôËßhÅ\u0005\u0096¢m?{Ü2y\u0016\u0016\u0004³GPmí>\u008a\u0005'\u0003Å¾b¯ÿ©\u009c\u00959\u009fÖ÷sè\u0010Û\u00adÉJ\u009açi\u007fB\u001d³º\u00adW\u0099ô\u009b\u0091ó.ôË¯hÚ\u0005Á¢4?3Ü-y\u0017\u00160³kPqím\u008a\u001c'KÅ¼b¤ÿ¢\u009c\u00829\u0084Öý\u0012\u001cpí×ó:Ç\u0099Åü\u00adCª¦ñ\u0005\u0095h\u0092ÏjRr±'\u0014\u001a{AÞi==\u0080:ç\u0002J\n¨¿\u000f¢\u0092é\u007fB\u001d¹º¬W\u009bô\u0085\u0091ÿ.¸ËóhÙ\u0005Å¢\u0004?3Ü1y\u001a\u0016\u0000³vPpíY\u008aK'\u0014Åïbåÿ \u009c\u00959\u0083Öûsù\u0010í\u00adÒJýç'\u0084p!s\u007fW\u001d¹ºíW\u009eô\u0086\u0091õ.ãËìhÒ\u0005Ï¢??1Ü3bN\u0000 §ôJ\u0087é\u009f\u008cì3úÖðuÉ\u0018Ö¿%\"(Ávd\t\u000b\u0003®hM`ð{\u0097\u0004:SØ©\u007f½â¹\u0081\u008c$\u0086Ë÷nà\rô°ÆWÏ\u00adìÏ0h/\u0085\u0006&\u000eC{ü{\u0019%ºM×\u001epåR¯0A\u0097\u0015zfÙd¼\u000b\u0003\u0003æ\u001cEk(2\u008fÊ\u0012ßñÉTæ;ö\u009e\u0099}ÃÀ\u0097§¯\u007fQ\u001d³º°W\u0088ôÄ)³KGìU\u0001w¢8Ç\u0016x\u001e\u009d\u001c>lS ôÁiÆ\u008aË/ @àå\u0095\u0006\u0085»\u0089Ü¿Éü«\u001b\f\u0006á!Bo'Z\u0098H}\u0006Þx³g\u0014\u009a\u0089\u0092j\u0082Ï¿ ¾\u0005Ã\u007fT\u001d³º®W\u0089ôÇ\u0091é.ñË®hÛ\u0005Ï¢0?1Ü\u001ey\u0011\u0016\u000e³uPpít\u008aR\u007fT\u001d³º®W\u0089ôÇ\u0091é.ñË®hÑ\u0005Í¢??\u000bÜ%y\u0017\u0016\u0001³kP|ír\u008aJ\u007fW\u001d¹ºíW\u0097ô\u008c\u0091è.ùËåhÑ\u0005\u0080¢:?:Ü%y\u0000\u0016\u0000³qPqí(\u008aB'IÅ´b¿ÿ£\u007fW\u001d¹ºíW\u009eô\u0086\u0091õ.ãË®hÌ\u0005Ë¢6?!Üoy\u0013\u0016\u0019³|PJíh\u008aR'AÅ¼\u007fW\u001d¹ºíW\u0093ô\u008d\u0091÷.¹ËâhÈ\u0005Ç¢7?0Üoy\u0014\u0016\u0006³vPríc\u008aA'\\Å«b£ÿ©\u009c\u0084\u007fW\u001d¹ºíW\u008cô\u009b\u0091õ.óËõhÞ\u0005Ú¢u?6Ü4y\u001b\u0016\u0003³|P;í`\u008aZ'BÅ¾b¯ÿµ\u009c\u00809\u009fÖ÷så\u0010ð\u007fW\u001d¹ºíW\u008fô\u0090\u0091é.ãËåhÐ\u0005\u0080¢9?!Ü(y\u001e\u0016\u000b³6Psío\u008a]'KÅ¼b¸ÿ·\u009c\u00829\u0084Öðsÿ\u007fW\u001d¹ºíW\u008fô\u0090\u0091é.ãËåhÐ\u0005ñ¢>?,Ü5y\\\u0016\r³mP|íj\u008aW'\u0002Å¿b£ÿ©\u009c\u00979\u0088Öìsû\u0010ö\u00adØJÌç+ø`\u009a\u008e=ÚÐ½s»\u0016Ã©ÄLØïø\u0082·%\u000e¸\u0016[\u001fþ)\u0091<4\u0001×DjX\rj |B\u008bå\u008fx\u0080\u001bµ¾³QÇôÈ\u007fW\u001d¹ºíW\u008aô\u008c\u0091ô.óËïhÏ\u0005ñ¢??8Ü*y\u001f\u0016A³zP`ío\u008a_'HÅ÷b¬ÿ®\u009c\u009e9\u008aÖûsù\u0010ô\u00adÃJËç1\u0084<\u007f\r®JÌµÏ\u0088\u007f\f\u007f\n\u001d²º¦W\u008aôÆ\u0091ë.òËíhÈ\u0005ñ¢+?=Ü1y\u0017\u007f\n\u001d²º¦W\u008aôÆ\u0091é.øËãhÖ\u0005Ë¢/?{Ü#y\u0013\u0016\u001c³}Pwíg\u008a]'HÅ\u0086b\u00adÿ¢\u009c\u009e9\u0094Öú° Ò\u0098u\u008c\u0098 ;ì^ÃáÒ\u0004É§üÊám\u0005ðQ\u0013\f¶=Ù+|K\u009f[\u007f\n\u001d²º¦W\u008aôÆ\u0091é.øËãhÖ\u0005Ë¢/?{Ü0y\u0017\u0016\u0002³mPqÁ\u0010£¿\u0004 é\u0095JÜ/ñ\u0090èu÷ÖÒ»ë\u001c5\u0081<b:Ç\u000b¨\u0010\u007f\n\u001d¥ººW\u008fô\u009d\u0091ÿ.úË¯hÑ\u0005Ç¢9?{Ü-y\u001b\u0016\r³{PJík\u008aR'@Åµb¥ÿ¤\u009c¯9\u0089Öûsé\u0010ñ\u00adÖJýç.\u0084-!(¾\u0003[Møo\u0095f'\u001dE¥â±\u000f\u009d¬ÑÉïvó\u0093ã0õ]Þú<g0\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhâ\u0005Ú¢2?9Ü$\u007f\n\u001d²º¦W\u008aôÆ\u0091é.øËãhÖ\u0005Ë¢/?{Ü#y\u0001\u0016\u001b³~Pzíj\u008aW'IÅ«b®\u007f\n\u001d¥ººW\u008fô\u009d\u0091ÿ.úË¯hÑ\u0005Ç¢9?{Ü-y\u001b\u0016\r³zPfír\u008aU'CÅµb®ÿ¢\u009c\u00829²Öôså\u0010í\u00ad\u009fJÑç0¨\u001fÊ§m³\u0080\u009f#ÓFíùñ\u001cá¿ÉÒØu-è$\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhÚ\u0005×¢)?;\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhÐ\u0005Ë¢<?:\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhÒ\u0005Ü¢2?1\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhË\u0005Ã¢(?3\u0002\u000f`·Ç£*\u008f\u0089ÃìýSá¶ñ\u0015ÈxÌß?B8¡4\u0004\u0014\u007f\n\u001d²º¦W\u008aôÆ\u0091ø.äËôhâ\u0005Ç¢6?1\u009bßùg^w³]\u0010]u`Ê&/:\u008c\u001fá\u0015FâÛî8õ\u009dÃòÉWâ´î\t«n\u0084ÃÖ!n\u0086l\u001bfxNõ\u001b\u0097ª0¼Ý\u0099~×\u001bü¤ïAÿâÈ\u008fÐ(=µ6V\u007fó!\u009c\r9}ÚWg\u007f\u0000C\u00adOO\u00adè¿u\u0090\u0016\u008e³\u0090\\ëùÿ\u009açXJ:æ\u009dñpÓÓÊ¶õ\t¾ì¯O\u008d\"\u0081\u0085i\u0018`ûr\u0083Úá\u007fFj«\u0013\b\u001c\u007f\n\u001d¦º±W\u0093ô\u008a\u0091µ.äËåhÑ\u0005È¢t?9Ü y\u0002\u0016\u001c\u007fB\u001d¤º¢W\u0090ô\u0085\u0091õ.ôË®hÚ\u0005Á¢7?0Ü'y\u001b\u0016\u001c³pP;íu\u008a\\\u007fI\u001d¿º¡W»ô¥\u0091ß.ÄËßhß\u0005Ý¢/?zÜ2y\u001d\u007f\n\u001d³º·W\u009fôÆ\u0091÷.òËähÔ\u0005Ï¢\u0004?7Ü.y\u0016\u0016\n³{Pfí(\u008aK'AÅµp\u0093\u0012nµbXMûN\u009e:!\"Ä7g\u0002\n\t«óÉJnN\u0083f ?E\u000eú\u0001\u001f\f¼*Ñ#vÑ\u007f\n\u001d²º¢W\u0088ô\u0088\u0091µ.óËïhÊ\u0005À¢7?;Ü y\u0016\u0016\u001c³7P;íb\u008aC'\u0003Å¸bºÿ·\u009c\u00839ÃÖæsæ\u0010è\"ç@Kç\\\n~©gÌXs\u0019\u0096\u001d5%X*ÿØbß\u0081Ã\u008fµínJx§O\u0004Xa$Þ3;?ár\u0083Ê$ÚÉðjð\u000fÍ°\u0082U\u0091ö¶\u009bµ<\f¡\\BKçe\u0088q-\tÎ\u0001s\u001b\u00148¹{[ÂüÇaÍ\u0002§§¥HÉí\u0090\u008e\u00933¤ÔôyJ\u001aY¿^ |Åtf\u0012\u000b\u0018¬0Q;òv\u0094È9ÓÚî\u007fùàð\u0085\u0087&\u0092".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
        f28068b = cArr;
        f28069c = 7872024809271205334L;
    }

    public fO27287(Context context) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            m66constructorimpl = Result.m66constructorimpl(applicationContext);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        this.f28076a = (Context) component13.vD14832N6715(bk.component5(m66constructorimpl), context);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:165|(1:167)|168|169|(1:171)(1:343)|172|173|(1:175)|176|(5:178|(1:180)|181|182|(21:184|185|186|(1:188)|189|(1:191)(4:302|(1:304)|305|306)|192|(2:194|(16:196|(2:197|(6:199|200|(1:202)|203|204|(1:298)(3:206|(2:208|(5:210|(1:212)|213|214|(1:216)(1:285))(6:287|288|(1:290)|291|292|(1:294)(1:295)))(2:296|297)|286))(2:299|300))|217|218|219|(2:220|(4:222|(6:224|225|(1:227)(1:280)|228|229|(2:232|233)(1:231))|281|282)(2:283|284))|234|235|236|(2:238|(2:240|(5:242|243|(2:245|(1:247)(4:262|263|264|265))(1:269)|248|(7:250|251|252|253|(1:255)|256|257)))(4:271|272|273|274))|278|252|253|(0)|256|257))|301|219|(3:220|(0)(0)|282)|234|235|236|(0)|278|252|253|(0)|256|257))|307|(7:309|310|(1:312)(1:336)|313|314|(6:318|(3:320|(2:322|(1:325)(1:324))|326)|328|(1:330)(1:333)|331|332)|327)|337|338|(1:340)(1:342)|341|185|186|(0)|189|(0)(0)|192|(0)|301|219|(3:220|(0)(0)|282)|234|235|236|(0)|278|252|253|(0)|256|257) */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0fed, code lost:
    
        r3 = ((~r1) & r63) | (r1 & r14);
        r7 = -r3;
        r3 = ((r3 & r7) | (r3 ^ r7)) >> 31;
        r2 = r2 & (~r3);
        r1 = r1 & r3;
        r1 = (r1 & r2) | (r2 ^ r1);
        r2 = (char) (android.view.ViewConfiguration.getFadingEdgeLength() >> 16);
        r3 = -android.graphics.drawable.Drawable.resolveOpacity(0, 0);
        r7 = (r3 ^ 349) + ((r3 & 349) << 1);
        r3 = -android.text.TextUtils.indexOf(r4, r4, 0);
        r9 = (r3 ^ 17) + ((r3 & 17) << 1);
        r3 = new java.lang.Object[1];
        b(r2, r7, r9, r3);
        r2 = (java.lang.String) r3[0];
        r3 = (char) (6383 - android.text.TextUtils.indexOf((java.lang.CharSequence) r4, '0', 0));
        r7 = -android.graphics.Color.red(0);
        r8 = (r7 ^ 589) + ((r7 & 589) << 1);
        r7 = -(-(android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16));
        r9 = ((r7 | 6) << 1) - (r7 ^ 6);
        r7 = new java.lang.Object[1];
        b(r3, r8, r9, r7);
        r3 = (java.lang.String) r7[0];
        r7 = new java.io.File(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x105f, code lost:
    
        if (r7.exists() == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x1065, code lost:
    
        if (r7.isFile() == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x1067, code lost:
    
        r2 = new java.util.Scanner(new java.io.FileInputStream(r7));
        r7 = (char) android.widget.ExpandableListView.getPackedPositionType(r26);
        r8 = -(android.view.ViewConfiguration.getGlobalActionKeyTimeout() > r26 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == r26 ? 0 : -1));
        r8 = new java.lang.Object[1];
        b(r7, (r8 & 230) + (r8 | 230), 2 - android.text.TextUtils.indexOf(r4, r4), r8);
        r2 = r2.useDelimiter((java.lang.String) r8[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x109e, code lost:
    
        if (r2.hasNext() == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x10a0, code lost:
    
        r7 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x10a6, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x10ad, code lost:
    
        if (r7.contains(r3) == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x10af, code lost:
    
        r2 = com.fingerprintjs.android.fpjs_pro_internal.fO27287.f28071e;
        r3 = ((r2 | 81) << 1) - (r2 ^ 81);
        com.fingerprintjs.android.fpjs_pro_internal.fO27287.f28070d = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x10c0, code lost:
    
        if ((r3 % 2) == 0) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x10c2, code lost:
    
        r2 = (r63 & (-1927)) | (r14 & 1926);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x33bc, code lost:
    
        r2 = ~(r63 & 151);
        r3 = r63 | 151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x10c9, code lost:
    
        r2 = ~(r63 & 260);
        r3 = r63 | 260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x10a5, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 5945 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0f66  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x1201  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x1451  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x1564 A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x164c A[Catch: all -> 0x3594, TRY_ENTER, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x26ed A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x2738  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x2857  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x3106  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x331d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x3436 A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x3271 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x273d A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x3511  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x1547 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x13f1  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0fec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0dc8  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0c8f  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0a59 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0aa3 A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0ba5 A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0c88  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0cdd A[Catch: all -> 0x3594, TryCatch #1 {all -> 0x3594, blocks: (B:6:0x00e9, B:8:0x00f6, B:9:0x013f, B:19:0x0296, B:21:0x02a3, B:22:0x02db, B:29:0x03cd, B:31:0x03da, B:32:0x0416, B:40:0x0656, B:42:0x065c, B:43:0x069a, B:63:0x094b, B:65:0x0958, B:66:0x0992, B:75:0x0a96, B:77:0x0aa3, B:78:0x0ae4, B:84:0x0b96, B:86:0x0ba5, B:87:0x0bea, B:92:0x0cd0, B:94:0x0cdd, B:95:0x0d1b, B:104:0x0f73, B:106:0x0f80, B:107:0x0fbe, B:134:0x12c0, B:136:0x12cd, B:137:0x1307, B:149:0x1453, B:151:0x1460, B:152:0x149f, B:159:0x155e, B:161:0x1564, B:162:0x15a4, B:165:0x164c, B:167:0x165d, B:168:0x169f, B:173:0x179d, B:175:0x17aa, B:176:0x17eb, B:178:0x17f4, B:180:0x180c, B:181:0x184b, B:186:0x26e0, B:188:0x26ed, B:189:0x272f, B:200:0x2ba6, B:202:0x2bb3, B:203:0x2bee, B:210:0x2ccf, B:212:0x2cdc, B:213:0x2d10, B:288:0x2dbd, B:290:0x2dca, B:291:0x2dfd, B:225:0x311f, B:227:0x3130, B:228:0x3182, B:253:0x3429, B:255:0x3436, B:256:0x3471, B:302:0x273d, B:304:0x2755, B:305:0x2796, B:310:0x2511, B:312:0x251e, B:313:0x2568, B:397:0x0534, B:399:0x0541, B:400:0x0581, B:410:0x05dc, B:412:0x05e9, B:413:0x0626), top: B:5:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0d59  */
    /* JADX WARN: Type inference failed for: r64v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] D8871(android.content.Context r62, int r63, int r64, int r65) {
        /*
            Method dump skipped, instructions count: 13725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.fO27287.D8871(android.content.Context, int, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:4:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 + 103
            int r8 = r8 * 4
            int r8 = 3 - r8
            byte[] r0 = new byte[r0]
            r1 = 0
            int r7 = 0 - r7
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.fO27287.f28074h
            if (r2 != 0) goto L17
            r4 = r1
            r3 = r2
            r2 = r8
            goto L2e
        L17:
            r3 = r1
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r1)
            return r6
        L27:
            r3 = r2[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r2
            r2 = r5
        L2e:
            int r6 = r6 + r8
            r8 = r2
            r2 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.fO27287.a(byte, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(char r26, int r27, int r28, java.lang.Object[] r29) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.fO27287.b(char, int, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:4:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 6 - r6
            int r7 = r7 + 97
            int r8 = r8 * 3
            int r0 = r8 + 1
            byte[] r0 = new byte[r0]
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.fO27287.f28072f
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r7
            r7 = r6
            goto L30
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            int r6 = r6 + 1
            r0[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r6 = -r6
            int r1 = r1 + r6
            int r6 = r1 + 6
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.fO27287.c(int, short, short, java.lang.Object[]):void");
    }

    public static void d() {
        f28072f = new byte[]{56, -38, -79, 117, -6, 5, -3};
        f28073g = 78;
    }

    public static void e() {
        f28074h = new byte[]{13, -123, -100, -11};
        f28075i = 131;
    }
}
