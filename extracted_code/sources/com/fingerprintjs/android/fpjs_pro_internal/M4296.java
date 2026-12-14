package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class M4296 {

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f27273c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f27274d;

    /* renamed from: e, reason: collision with root package name */
    public static int f27275e;

    /* renamed from: f, reason: collision with root package name */
    public static int f27276f;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f27277g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final int f27278h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static final int f27279i;

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f27280j = null;

    /* renamed from: a, reason: collision with root package name */
    public final bh f27281a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f27282b = LazyKt.lazy(C1914a0.f27876c);

    static {
        h();
        f27279i = 1;
        g();
        f27275e = 0;
        f27276f = 1;
        char[] cArr = new char[2156];
        ByteBuffer.wrap("\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ô«>²{º±ÁíÈ Ï|×¥ÞÜå ìcô¡ûÉ\u0002\u001c\tL\u0011\u008e\u0018ì\u001f\u0002&G.\u00945È<\f\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ô«>²{º±ÁíÈ Ï|×¥ÞÜå1ìnôµûÞ\u0002&\t[\u0011\u008d\u0018Á\u001f\u0012&C.\u0091´\u009cLiEª^ÿVdob`¨yíq'\n{\u0003¶\u0004ê\u001c3\u0015J.¤'è?=0N_Õ§7®ÿµ³½-\u0084!\u008bá\u0092¬\u009a\u007fá8èóïÿ÷uþ3ÅòÌ¼Ô|Û\r\"Õ)\u00881}8\u000e?Ï\u0006\u009c\u000e^\u0015\u0011\u001cÄc\u0089\u0004\u0007üóõ îqæÿßúÐ;É4Á¨ºô³+´r½JE¾LmW<_²f ixp:x»\u0003»\n{\r \u0015ýã\u009d\u001b\u007f\u0012ª\të\u0001+8v7¢.¯&\u0010]ZT\u0093S÷K,Bqy\u0092pñh&gMl@\u0094µ\u009dr\u0086!\u008eö·ö¸5¡>©ïÒ´ÛjÜ+ÄáÍ¦%ZÝùÔzÏpÇ¿þññ(è4àª\u009bã\u0092 \u0095p\u008d¯\u0084ç¿(¶U®¦¡ÓX\u0000SmK\u0094BÐE\u000f|\u000b\u007fW\u0087ô\u008ew\u0095}\u009d²¤ü«%²9º§ÁîÈ-Ï}×¢Þêå%ìXô«ûÞ\u0002\r\t`\u0011\u0099\u0018Ý\u001f\u0002&\u0005Uê\u00ad\b¤À¿\u008c·I\u008e\u0016\u0081Ü\u0098Ø\u0090Yë\u0002âËåÀýAô\nÏÃÆ\u0089ÞGÑu(ê#°\u007fG\u0087ò\u008e>\u0095q\u009d²¤ë,»ÔYÝ\u0091ÆÝÎ\u0018÷Gø\u008dá\u0089é\u0006\u0092S\u009b\u0096\u009c\u0091\u0084\u0012\u008dW¶\u009d¿Ã§\"¨GQåZàB)KoLµu«}'fuo¶\u0010ê\u0018.\u0001}\n¼\u007f\n\u0087è\u008e \u0095l\u009d©¤ö«<²8º·ÁâÈ'Ï ×£Þæå,ìrô\u0093ûö\u0002T\tO\u0011\u008f\u0018Ü\u001f\u0001\u007f\n\u0087è\u008e \u0095l\u009d©¤ö«<²8º¹ÁâÈ+Ï ×¡Þêå#ìiô ûÖ\u0002\f\ti\u0011°\u0018Ã\u001f\u0003&X.\u00855\u0085<\u001aC@\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ý«4²zº ÁìÈ<Ïj×¾Þ÷\u007fW\u0087ô\u008ew\u0095}\u009d¨¤ú«=²sºûÁãÈ&Ï|×¹P±¨\u0004¡Âº\u0096²B\u008bG\u0084Å\u009d\u0088\u0095[\u001a/âÎë\u000eðUø\u009bÁ\u0099Î\u0012×[ß\u009c¤Ë\u00ad\u001fªS²\u009b»Ò\u0080\u0001\u0089O\u0091\u0093\u007fK\u0087þ\u008e4\u0095j\u009d®¤õÄ\u0082<!Ög.Ä'G<_4\u009f\rÌ\u0002\u0005\u001bR\u0013\u0086hÏaWfR~\u009cwÝL\u0004EQ]\u0094Rè«= z¸¿±æ¶3\u007fB\u0087þ\u008e7\u0095f\u007fU\u0087þ\u008e+\u0095l\u009d´¤à«%²9º¦ÁòÈ:Ï!×¯Þçåoìcô ûÙ\u0002\f\tX\u0011Ó\u0018Ô\u001f\u0001&B.Û5Í<\bCDK\u0088RüY\u0006`Wh\u0090o\u0004vk~º\u0085ó\u008c7\u0093t\u009b¥¢ð©9\u008cþtU}\u0080fÇn\u001fWKX\u008eA\u0092I\r2Y;\u0091<\u008a$\u0004-L\u0016Ä\u001fÈ\u0007\u000b\brñ§úóâxë\u007fìªÕéÝpÆfÏ£°ï¸#¡Wª\u00ad\u0093ü\u009b;\u009c¯\u0085Ä\u008d\u0011vX\u007f\u009c`Õh\u000e\u007fU\u0087þ\u008e+\u0095l\u009d´¤à«%²9º¦ÁòÈ:Ï!×¯Þçåoìcô ûÙ\u0002\f\tX\u0011Ó\u0018Á\u001f\u001e&\u0019.\u00965Ú<\u0000à&\u0018\u008d\u0011X\n\u001f\u0002Ç;\u00934V-J%Õ^\u0081WIPRHÜA\u0094z\u001cs\u0010kÓdª\u009d\u007f\u0096+\u008e \u0087²\u0080m¹j±êª¹£y\u007fU\u0087þ\u008e+\u0095l\u009d´¤à«%²9º¦ÁòÈ:Ï!×¯Þçåoìcô ûÙ\u0002\f\tX\u0011Ó\u0018Á\u001f\u001e&\u0019.\u00985È<\n\u0014Æìmå¸þÿö'ÏsÀ¶ÙªÑ5ªa£©¤²¼<µt\u008eü\u0087ð\u009f3\u0090Ji\u009fbËz@sRt\u008dM\u008aE\u000b^VW\u0099\u007fS\u0087ù\u008e6\u0095g\u009d®¤õ\u007f\n\u0087ë\u008e+\u0095p\u009d¾¤¼«<²xº±ÁþÈ%Ïj×¾³ÀKjB¥YôQ)hug§~÷v2\u0014 ìBå\u008aþÆö\u0003Ï\\À\u0096Ù\u0092Ñ\u0019ªS£\u0082¤È¼\u0002µ^\u008e\u0084\u0087ß\u009f\u0004\u0090>i¤büz9s}t´MêE,^,W°(ü 49}2®\u000bà\u0003\u0010\u0004\u0082\u001dÖ\u0015\u0007îAç\u009cøÉðSÉUÂ\u0080ÛÑ\u007f\n\u0087í\u008e<\u0095q\u009d¹¤ü«#²8º¹ÁâÈ+Ï9×ùÞ¬å)ìpôêûÚ\u0002\f\t[\u0011\u0094\u0018Ü\u001f_&G.\u00875Â<\u0004CNK\u009fRÚYO`Ph\u008co5v}~°\u0085ê\u008c \u0093?\u009b¤¢ú\u009b[c¼jmq yè@\u00adOrVi^è%³,z+h3¨:ý\u0001x\b!\u0010»\u001f\u0082æ_í\rõÃü\u008fûPÂ\tÊ×Ñ\u009fØJ§P¯Ë¶\u009b½^\u0084\u0012\u008cÛ\u008b}\u0092;\u009a a¿hm\u009d\u0004eæl.wb\u007f§FøI2P6X·#ì*%-75÷<¢\u0007,\u000ee\u0016¤\u0019Àà\u0013ënó\u0092úÔý\u001bÄUÌ¤×ÌÞ\t¡U©\u0086°ß»\t\u0082H\u008a\u0088\u008d0\u0094:\u009c²gãn-q1yª@ô\u009c$dÐm\u0003vR~ÜGÔH\u0011QPY\u008f\"\u008a+\u000e,O4\u008a=Ù\u0006A\u000fJ\u0017\u0087\u0018úá\"êuò ûøü-ÅoÍ²Öæß\" /¨±±î\u007fb\u0087þ\u008e7\u0095f\u009d°¤ü«%²~ººÁå\u007fP\u0087õ\u008e2\u0095q\u009d²¤ä«?\u007fF\u0087ó\u008e+\u0095p\u009d°¤ú«$²zQX©û x»`³ \u008aó\u0085:\u009cm\u0094¹ïðæhádù§ðúË'ÂkÚ¯\u007fS\u0087ù\u008e6\u0095g\u009då¤¥«!\u007fB\u0087þ\u008e7\u0095z\u009d¯¤ú«2\u007fB\u0087þ\u008e7\u0095z\u009d¯¤ú«2²Hº\u00adÁ³È\u007fûã\u0003_\n\u0096\u0011Û\u0019\u000e [/\u00936é>\fE\u0012LÞKñSZZ\u0016\u007fW\u0087ô\u008ew\u0095o\u009d¯¤ü«5²bº¶ÁÿÈgÏb×¢Þçå$ìk\u007fV\u0087ÿ\u008e2\u000eÖö`ÿºäåì*ÕqÚ¨ÃóÐ\u0080(\u000f!Í:Û2k\u000b\u0002\u0004Û\u001d\u0087\u0015Xn\u0002gÈ`ËxOq\bJ×CÃ[bT7\u00adï¦´¾t·2Í\u00065\u0097<_'\u000f/Ð\u0016\u0098\u0019W\u0000U\bäs\u00adz`}MeÍl\u0094WJ^\tFÓIù°}»2£íªñ\u00adk\u0094m\u009c¡\u0090ûhja¢zòr-KeDª]¨U\u0019.P'\u009d °801i\n·\u0003ô\u001b.\u0014\u0004í\u0080æÏþ\u0010÷\fð\u0096É\u0090Á\\ÚkÓÀ¬\u0084\u007fW\u0087ô\u008ew\u0095w\u009d¼¤á«5²`º´ÁùÈ,Ìÿ4I=\u0088&Æ.\u0006\u0017G\u0018\u009f\u0001Â\u000e\u0093ö9ÿöä§ì%Õe\u007fW\u0087ú\u008e7\u0095|\u009dµ¤æëù\u0013Z\u001aÙ\u0001Á\t\u00010R?\u009b&Ì.\u0018UQ\\É[ÃC\u0011JLq\u0081xÍP\r¨®¡-º.²â\u008b»\u0084e\u009d(\u0095ãîÿçbà0øúñ¬2@\u007fW\u0087ô\u008ew\u0095l\u009d¸¤ð«$²eº°½\u001a\u009cVdõmvv|~©GûH<QrYú\"ú+:,a4¨=÷\u0006#\u000fr\u007fC\u0087î\u008e5\u0095s\u009d\u0082¤ë«i²!\u007fW\u0087ô\u008ew\u0095}\u009d¨¤ú«=²sºûÁíÈ Ïa×ªÞæå3ìwô·ûÒ\u0002\u0017\tK\u007fB\u0087þ\u008e7\u0095z\u009d¯¤ú«2²8º¦ÁïÈ\"Ï ×ªÞæå/ìbô·ûÒ\u0002\u001a\u007fB\u0087þ\u008e7\u0095z\u009d¯¤ú«2²Hº\u00adÁ³È\u007fÏ ×¾Þçå*ìXô½û\u0083\u0002O\t\u0010\u0011\u009a\u0018Ö\u001f\u001f&R.\u00875Â<\nCpK\u0095R\u009bYWêD\u0012ø\u001b1\u0000|\b©1ü>4'>/´Tâ] ZnB§Kàp\u0018yra§nÖ\u0097P\u009c^\u0084\u009e\u008dÛ\u008a\u0012³C»\u009a Î\u007fB\u0087þ\u008e7\u0095z\u009d¯¤ú«2²8º£ÁéÈ&Ïw×õÞµå1ì(ô³ûÙ\u0002\u0016\tG\u0011Å\u0018\u0085\u001f\u0001Í\u00925$<æ'¨/a\u0016&\u0019®\u0000´\bas0zÆ}¸eml;Wþ^¹FpI4°Ñ»×£\u001bªL\u00adÆ\u0094\u0082\u009cK\u0087\u001e\u008eËñ\u0096ù^à,ëÉÒÏÚ\u0003\u0013-ë\u008eâ\rù\u0007ñÈÈ\u0086Ç_Þ\u0001ÖÀ\u00ad\u0090¤W£\u0010»Å}\u000e\u0085\u00ad\u008c.\u0097$\u009fë¦¥©|°'¸áÃ³ÊwÍ3ÕºÜ¸çmî7öðù\u0086\u0000\u000e\u000b\u0000\u0013Í\u001a\u0084\u001dO$\u000b,Þ7\u0082>BA\u001fIÚP\u008e\u007fd\u0087õ\u008e=\u0095m\u009d²¤ú«5²:º\u00adÁ³È\u007f\u007fW\u0087ô\u008ew\u0095}\u009d¨¤ú«=²sºûÁïÈ Ï|×½Þïå ì~ôëûÒ\u0002\u001d\u007fQ\u0087þ\u008e*\u0095k\u009dðN^¶ç¿\"¤y¬á\u0095ò\u009a5\u0083f\u008béðèù>þpæªï¼Ô#ÝgÅ¸ÊÙ3\u0018\u007fT\u0087þ\u008e4\u0095j\u009dó¤û«&²9º¸ÁêÈ Ïa×¦Þæå8ìt\u007fT\u0087þ\u008e4\u0095j\u009dó¤à«7²9º³ÁêÈ\"Ïj×\u0092Þàå ìjô ûÉ\u0002\u0018\u007fT\u0087þ\u008e4\u0095j\u009dó¤à«7²9º¹ÁèÈ-ÏP×©Þæå/ìtô¬ûÏ\u0002\u0000\u007fW\u0087ô\u008ew\u0095t\u009d¸¤á«?²rº¹Á¥È(Ïa×©Þñå.ìnô¡û\u0095\u0002\b\tZ\u0011\u0090\u0018Æ\u001f\u0015\u007fW\u0087ô\u008ew\u0095}\u009d²¤ü«%²9º¤ÁîÈ$Ïz×ãÞâå7ìcô\u009aûÕ\u0002\u0018\tR\u0011\u0098\u007fW\u0087ô\u008ew\u0095p\u009d¹¤þ«\u007f²uº ÁâÈ%Ïk×ãÞåå(ìiô¢ûÞ\u0002\u000b\tO\u0011\u008f\u0018Ú\u001f\u001f&C\u007fW\u0087ô\u008ew\u0095o\u009d¯¤ü«5²bº¶ÁÿÈgÏm×¸Þêå-ìcôëûÝ\u0002\u0010\tQ\u0011\u009a\u0018Ö\u001f\u0003&G.\u00875Â<\u0007C[\u0088Äpgyäbÿj7Ss\\¶EáM+66?¸8é 7)|\u0012¶\u001bº\u00030\fAõ\u0084þËæ\u000bïRè\u0092ÑÖÙ\u000fÂVË\u008e$¥Ü\u0006Õ\u0085Î\u009eÆVÿ\u0012ð×é\u0080áJ\u009a&\u0093Þ\u0094\u0085\u008cK\u0085_¾Ñ·\u0080¯^ %YïRãJiC(Dí}¢ubn+gë\u0018¯\u0010v\t?\u0002çð¿\b\u001c\u0001\u009f\u001a\u0081\u0012P+\u0015$Ý=\u00905ONMGÃ@\u0092XLQ\u0007jÍcÁ{Kt:\u008dÿ\u0086°\u009ep\u0097)\u0090é©\u00ad¡tº-³õ\u007fW\u0087ô\u008ew\u0095i\u009d¸¤ý«5²xº§ÁÔÈ-Ïc×¦Þîåoìeô°ûÒ\u0002\u0015\t[\u0011Ó\u0018Õ\u001f\u0018&Y.\u00925Î<\u001bC_K\u009fRÊY\u000f`S\u007f\rK¯³\u001d\u007f\u001f\u007f\f\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤â«4²zº ÁÔÈ9Ïf×½Þæ\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤à«>²tº¾ÁîÈ=Ï ×¯Þâå2ìbô§ûÚ\u0002\u0017\t[\u0011¢\u0018Ô\u001f\u0014&Y.\u008c5Ï\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤à«>²tº¾ÁîÈ=Ï ×ªÞæå/ì~ô¡\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤à«>²tº¾ÁîÈ=Ï ×¼Þæå,ìrô¡\u009d\u0017eõl=wq\u007fïFÿI)PgX½#É* -`5±<ý\u00079\u007f\n\u0087è\u008e \u0095l\u009d©¤ö«<²8º¹ÁâÈ+Ï ×¡Þêå#ìdô\u009aûÖ\u0002\u0018\tS\u0011\u0091\u0018Ü\u001f\u0012&h.\u00915Î<\u000bCZK\u008aRüY\u0010`Bh\u0088o.v7~¬\u0085òA\u0005¹ð°3«f£ý\u009aþ\u0095-\u008cl\u0084\u0085ÿãö6ñs\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ñ«\"²cº\u008aÁÿÈ Ïb×¨\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤à«>²tº¾ÁîÈ=Ï ×¯Þðå5ìaôªû×\u0002\u001d\tZ\u0011\u008f\u0018×\u0082\u0010zòs:hv`³YìV&O\"G£<ø512:*»#ð\u00189\u0011\u007f\t¬\u0006Õÿ\u0005ôJì\u008båÍâ\u000eÛ_Ó°ÈÛÁ\u001d¾\\¶Ù¯Ê¤\u0014?þÇ\u000bÎÈÕ\u009dÝ\u0006ä\u0005ëÖò\u0097ú@\u0081\u001c\u0088Þ\u008f\u009e{%\u0083Ð\u008a\u0013\u0091F\u0099Ý Þ¯\r¶L¾\u009dÅÝÌ\u0014ËOiÐ\u0091%\u0098æ\u0083³\u008b(²+½ø¤¹¬b×4ÞôÙ»\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ñ«\"²cººÁùÈ Ïj\u0087Þ\u007f+vèm½e&\\%SöJ·Bw920î7¼\u007f\n\u0087ÿ\u008e<\u0095i\u009dò¤ñ«\"²cº¥ÁìÈ(Ïf×½Þà»\rCøJ;QnYõ`öo%vd~\u008d\u0005å\f#\u000bm\u0087O\u007fºv}m.eù\\ùSpJ=Bç9 0`7%/é&¢\u001dw\u0014m\f®\u0003\u0086ú^ñUéÚà\u0085ç@Þ\u0019\u007f\n\u0087ö\u008e7\u0095k\u009dò¤ä«8²yº±ÁäÈ>Ï|×âÞÁå2ìsô\u0096ûÓ\u0002\u0018\tM\u0011\u0098\u0018×\u001f7&X.\u00995Ï<\fC]\u007f\n\u0087ë\u008e+\u0095p\u009d¾¤¼«8²xº¥ÁäÈ;Ï{×¾\u007f\u0015\u0087ý\u008e?\u0095?\u009dçOØ·9¾ù¥¢\u00adl\u0094n\u009bð\u0082 \u008akñ?ø´ÿ°ç~î!Õà\u007fB\u0087é\u008e8\u0095s\u009d±¤ü«2²9º²ÁäÈ%Ïk×«Þêå2ìoôëûÈ\u0002\u0016¶\u00adN\u0016Gß\\¼Tum2bæ{¬sS\b\u001c\u0001Ù\u0006Å\u001eZ\u0017\b\u0086&~Òw\u0001lPdÞ]ÒR\u0018K_C\u00908Æ1:6@.\u008e'Ë\u001c\b\u0015H\r\u009a\u0002¹û-ð~è½\u007fG\u0087÷\u008e,\u0095z\u009d®¤ç«0²tº¾Áø\u008b%sÑz\u0002aSiÝPÑ_\u0011FMN\u00945Ð<\u0015\u007f\n\u0087ÿ\u008e8\u0095k\u009d¼¤¼«5²xº¢ÁåÈ%Ï`×¬Þçå2ì(ôëûß\u0002\t\t\u0010\u0011\u009c\u0018Ã\u001f\u0001&D.Û5Ó<\u0004CC¬lT\u008d]MF\u0016NØwÚxTa\u0001iÆ\u0012\u0084\u001bA\u001c\u000f\u0004ÄË>3¨:i!')ç\u0010¦\u001f~\u0006#\u007f\n\u0087ÿ\u008e8\u0095k\u009d¼¤¼«<²~º¦ÁèÈfÏ\u007f×¿Þìå'ìnô©ûÞ\u0002\n\t\u0010\u0011\u009e\u0018Æ\u001f\u0003&\u0018.Å5\u0084<\nC@K\u0080R\u008dY\f`Nh\u0086o)vv~©\u0085ô\u008c!\u0093e\u009bù¢ø©.°d¸º¿äÆ.Íd".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
        f27273c = cArr;
        f27274d = -4272501711851190373L;
    }

    public M4296(bh bhVar) {
        this.f27281a = bhVar;
    }

    public static Object[] D8871(Context context, int i10, int i11, int i12) {
        return (Object[]) f(new Object[]{context, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)}, bh.a(), 1609898089, bh.a(), bh.a(), bh.a(), -1609898088);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:4:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r6, int r7, short r8) {
        /*
            int r8 = r8 * 2
            int r8 = 4 - r8
            int r6 = r6 * 4
            int r0 = 1 - r6
            int r7 = 106 - r7
            byte[] r0 = new byte[r0]
            r1 = 0
            int r6 = 0 - r6
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.M4296.f27280j
            if (r2 != 0) goto L17
            r4 = r1
            r3 = r2
            r2 = r8
            goto L2b
        L17:
            r3 = r1
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r1)
            return r6
        L25:
            r3 = r2[r8]
            r5 = r2
            r2 = r8
            r8 = r3
            r3 = r5
        L2b:
            int r8 = -r8
            int r2 = r2 + 1
            int r7 = r7 + r8
            r8 = r2
            r2 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.M4296.a(byte, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(char r36, int r37, int r38, java.lang.Object[] r39) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.M4296.c(char, int, int, java.lang.Object[]):void");
    }

    public static void d(int i10, int i11, byte b7, Object[] objArr) {
        int i12 = b7 * 3;
        int i13 = 99 - i10;
        int i14 = 4 - (i11 * 2);
        byte[] bArr = new byte[4 - i12];
        int i15 = 3 - i12;
        int i16 = -1;
        byte[] bArr2 = f27277g;
        if (bArr2 == null) {
            i13 = i14 + i13 + 6;
            i14++;
            i16 = -1;
            bArr2 = bArr2;
        }
        while (true) {
            int i17 = i16 + 1;
            bArr[i17] = (byte) i13;
            if (i17 == i15) {
                objArr[0] = new String(bArr, 0);
                return;
            }
            int i18 = i14;
            i13 = i13 + bArr2[i14] + 6;
            i14 = i18 + 1;
            i16 = i17;
            bArr2 = bArr2;
        }
    }

    public static /* synthetic */ Object f(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~(i15 | i11);
        int i17 = ~(i11 | i10);
        int i18 = i16 | i17;
        int i19 = ~i15;
        int i20 = ~i11;
        int i21 = (~(i19 | i10)) | (~(i19 | i20)) | (~(i20 | i10));
        int i22 = ~i10;
        int i23 = i21 | (~(i22 | i15 | i11));
        int i24 = (~(i22 | i20)) | i15 | i17;
        int i25 = 1274019840 * i13;
        int i26 = ((-325058560) * i14) + ((-1660944384) * i12) + i25 + ((-2001489518) * i24) + (i23 * (-2001489518)) + (2001489518 * i18) + ((-1019457937) * i11) + ((i15 * (-1019457937)) - 559939584);
        int j10 = Re.j.j(i14, 1167700406, (1962400304 * i12) + i15 + i11 + i13);
        if (Re.j.k(j10, 1407582208, (i14 * (-873382486)) + (i12 * (-1621399344)) + (i13 * (-1629561329)) + (i24 * 910) + (i23 * 910) + (i18 * (-910)) + (i11 * (-1629562239)) + ((i15 * (-1629562239)) - 1134582380), -1895432192, (867827712 * j10) + i26) == 1) {
            return i(objArr);
        }
        M4296 m4296 = (M4296) objArr[0];
        int i27 = f27276f;
        int i28 = (i27 & 29) + (i27 | 29);
        f27275e = i28 % 128;
        if (i28 % 2 == 0) {
            return m4296.b();
        }
        m4296.b();
        throw null;
    }

    public static void g() {
        f27277g = new byte[]{18, -63, 24, -102, 6, -5, 3};
        f27278h = 215;
    }

    public static void h() {
        f27280j = new byte[]{51, 94, -43, 1};
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:154|(1:156)|157|158|(3:160|(1:162)(1:379)|163)(1:380)|164|165|(1:167)|168|(5:170|(1:172)|173|174|(28:176|(1:178)(1:376)|179|180|(6:182|(2:184|(11:186|187|(1:189)(1:225)|190|191|(3:193|194|(7:196|(3:198|(4:200|(1:202)|203|204)(5:216|217|(1:219)|220|221)|209)(1:223)|210|(1:212)(1:215)|213|214|209))|224|206|207|208|209)(5:226|227|(1:229)|230|231))|233|234|(1:236)(1:374)|237)(1:375)|238|239|(1:241)|242|(1:244)(4:369|(1:371)|372|373)|245|(2:247|(16:249|250|(3:252|(2:253|(6:255|256|(1:258)|259|260|(1:285)(3:262|(2:264|(5:266|(1:268)|269|270|(1:272)(1:274))(5:276|(1:278)|279|280|(1:282)(1:283)))(1:284)|275))(2:286|287))|273)|288|(2:289|(4:291|(6:293|(13:297|298|299|300|301|302|303|304|(1:306)(1:355)|307|(2:309|(2:312|313)(1:311))|354|(0)(0))|363|360|354|(0)(0))|364|365)(2:366|367))|314|315|316|(2:318|(2:320|(5:322|323|(1:325)|326|(7:328|(1:330)(1:342)|331|332|(1:334)|335|336)))(4:345|346|347|348))|352|(0)(0)|331|332|(0)|335|336))|368|250|(0)|288|(3:289|(0)(0)|365)|314|315|316|(0)|352|(0)(0)|331|332|(0)|335|336))(1:378)|377|180|(0)(0)|238|239|(0)|242|(0)(0)|245|(0)|368|250|(0)|288|(3:289|(0)(0)|365)|314|315|316|(0)|352|(0)(0)|331|332|(0)|335|336) */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x2ab8, code lost:
    
        if (((r3 & r5) | (r3 ^ r5)) != 0) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x2bbe, code lost:
    
        if (((r3 & r5) | (r3 ^ r5)) != 0) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x299c, code lost:
    
        if (r0 != null) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x391a, code lost:
    
        r3 = (r2 & (-152)) | (r9 & 151);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x11de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x1421  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x1657  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x17fa A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x18ea A[Catch: all -> 0x3ad3, TRY_ENTER, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x1bc5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x2cf8 A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x2d3f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x2e45  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x2e62  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x3774  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x380c A[LOOP:9: B:292:0x3782->B:311:0x380c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x37fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x389b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x390b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x395e A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x390e  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x3826 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x2d44 A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x2cc0  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x3a68  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x17d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x15f8  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x1309 A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x13e8  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x140a  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x1167 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0f5b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0dc5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0ee8 A[Catch: all -> 0x3ad3, TryCatch #4 {all -> 0x3ad3, blocks: (B:6:0x0138, B:8:0x0145, B:9:0x018e, B:19:0x0379, B:21:0x0383, B:22:0x03c9, B:29:0x052e, B:31:0x053d, B:32:0x057a, B:37:0x078a, B:39:0x0790, B:40:0x07c6, B:42:0x090d, B:44:0x091c, B:45:0x0959, B:50:0x0b85, B:52:0x0b92, B:53:0x0bd0, B:60:0x0cc4, B:62:0x0cce, B:63:0x0d0c, B:82:0x0ede, B:84:0x0ee8, B:85:0x0f26, B:92:0x10e0, B:94:0x10ea, B:95:0x112f, B:121:0x14a6, B:123:0x14b0, B:124:0x14f3, B:136:0x1659, B:138:0x1666, B:139:0x16aa, B:148:0x17f4, B:150:0x17fa, B:151:0x1834, B:154:0x18ea, B:156:0x18fb, B:157:0x1938, B:165:0x1a53, B:167:0x1a5d, B:168:0x1a99, B:170:0x1aa2, B:172:0x1abc, B:173:0x1afc, B:187:0x28c9, B:189:0x28d3, B:190:0x291e, B:200:0x29b8, B:202:0x29ca, B:203:0x2a06, B:217:0x2abf, B:219:0x2ad0, B:220:0x2b0b, B:227:0x2943, B:229:0x294d, B:230:0x298b, B:239:0x2cee, B:241:0x2cf8, B:242:0x2d36, B:256:0x31d0, B:258:0x31da, B:259:0x3218, B:266:0x3314, B:268:0x331e, B:269:0x335e, B:276:0x3403, B:278:0x340d, B:279:0x3453, B:332:0x3954, B:334:0x395e, B:335:0x399f, B:369:0x2d44, B:371:0x2d5d, B:372:0x2d96, B:395:0x12fa, B:397:0x1309, B:398:0x1340, B:426:0x067a, B:428:0x0684, B:429:0x06ca, B:435:0x070c, B:437:0x0716, B:438:0x074f), top: B:5:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0f58  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x10de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object i(java.lang.Object[] r78) {
        /*
            Method dump skipped, instructions count: 15068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.M4296.i(java.lang.Object[]):java.lang.Object");
    }

    public final List b() {
        f27276f = (f27275e + 11) % 128;
        List list = (List) this.f27282b.getValue();
        int i10 = f27275e;
        f27276f = ((i10 ^ 95) + ((i10 & 95) << 1)) % 128;
        return list;
    }

    public final N14263A23323 e() {
        try {
            Object[] objArr = {0L, new C1919b0(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - Color.red(0)), 52 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 221 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = f27276f;
            int i11 = ((i10 | 59) << 1) - (i10 ^ 59);
            f27275e = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 64 / 0;
            }
            return n14263a23323;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
