package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.B1;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class D3 {

    /* renamed from: e, reason: collision with root package name */
    public static int f27049e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27050f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f27051g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static int f27052h = 1;

    /* renamed from: a, reason: collision with root package name */
    public final getAutofillType f27053a;

    /* renamed from: b, reason: collision with root package name */
    public final A3 f27054b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f27055c;

    /* renamed from: d, reason: collision with root package name */
    public final long f27056d;

    public D3(getAutofillType getautofilltype, A3 a32, boolean z5, long j10) {
        this.f27053a = getautofilltype;
        this.f27054b = a32;
        this.f27055c = z5;
        this.f27056d = j10;
    }

    public static int a() {
        int i10 = f27049e;
        int i11 = i10 % 7505660;
        f27049e = i10 + 1;
        if (i11 != 0) {
            return f27050f;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f27050f = elapsedRealtime;
        return elapsedRealtime;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i14;
        int i17 = ~i12;
        int i18 = (~(i16 | i17)) | (~(i16 | i10)) | (~(i17 | i10));
        int i19 = ~i10;
        int i20 = (~(i19 | i14)) | (~(i17 | i14));
        int i21 = ~(i16 | i19 | i17);
        int i22 = 1196425216 * i15;
        int i23 = 610271232 * i11;
        int i24 = (922746880 * i13) + i23 + i22 + ((-1134570258) * i21) + (i20 * (-1134570258)) + (1134570258 * i18) + (61854959 * i14) + ((-1963971821) * i10) + 932184064;
        int j10 = Re.j.j(i13, 2078889904, ((-2109949842) * i11) + i10 + i14 + i15);
        int i25 = i20 * 518;
        int i26 = i21 * 518;
        if (Re.j.k(j10, 458489856, ((-1524517520) * i13) + ((-843101306) * i11) + ((-573803307) * i15) + i26 + i25 + (i18 * (-518)) + (i14 * (-573802789)) + (i10 * (-573803825)) + 196542130, 64749568, (671350784 * j10) + i24) == 1) {
            D3 d32 = (D3) objArr[0];
            int i27 = f27051g;
            f27052h = (i27 + 45) % 128;
            getAutofillType getautofilltype = d32.f27053a;
            int i28 = (i27 ^ 69) + ((i27 & 69) << 1);
            f27052h = i28 % 128;
            if (i28 % 2 != 0) {
                return getautofilltype;
            }
            throw null;
        }
        final D3 d33 = (D3) objArr[0];
        try {
            Object[] objArr2 = {Long.valueOf(((Number) objArr[1]).longValue()), r0, r0, new Function1<SafeWithTimeoutProContext, Location>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.wB2645$2

                /* renamed from: d, reason: collision with root package name */
                public static final char[] f28516d;

                /* renamed from: e, reason: collision with root package name */
                public static final long f28517e;

                /* renamed from: f, reason: collision with root package name */
                public static int f28518f;

                /* renamed from: g, reason: collision with root package name */
                public static int f28519g;

                /* renamed from: h, reason: collision with root package name */
                public static final byte[] f28520h = null;

                /* renamed from: i, reason: collision with root package name */
                public static final int f28521i = 0;

                /* renamed from: j, reason: collision with root package name */
                public static final byte[] f28522j = null;

                static {
                    i();
                    f();
                    f28518f = 0;
                    f28519g = 1;
                    char[] cArr = new char[2156];
                    ByteBuffer.wrap("\u007f\nJù\u00140Þ{©êsÚ=\u001a\u0007AÒ\u0081\u009c;f|1¾ûíÅ\"\u008fTZ\u0089$Áîo¹°\u0083þM6\u0017bâ\u0086¬Ýv\u0004A¾\u000bð\u007f\nJù\u00140Þ{©êsÚ=\u001a\u0007AÒ\u0081\u009c;f|1¾ûíÅ\"\u008fEZ\u0084$Õîx¹\u008a\u0083éM5\u0017Oâ\u0096¬Ùv\u00017}\u0002\u008e\\G\u0096\fá\u009d;\u00adumO6\u009aöÔL.\u000byÉ³\u009a\u008dUÇ1\u0012ãl¼¦\t\u007f\nJî\u0014,Þ~©êsÐ=\u001a\u0007IÒ\u0090\u009c1fp1âûâÅ\u0012\u008fYZ\u0089$Ãît¹¦\u0083åM\u001a\u0017_â\u0094¬Ùv\u0011A¸\u000bçÕ4\u007f\nJø\u0014!Þn©êsÙ=\u0012\u0007\u0003Ò\u0095\u009c/fz1½\u007f\nJø\u0014!Þn©êsÎ=\u001c\u0007@ÒË\u009c-fg1¢ûõ\u007f\nJî\u00141Þn©¤sÏ=\u0011\u0007\u0002Ò·\u009c\u001bfX1¢ûóÅ\u0018\u008fqZ\u008c$Ñî|\u007f\nJù\u00144Þy©¤s\u0092=[\u0007NÒ\u0095\u009c(f|1£ûãÅ\u0012\u007fWJò\u0014{Þo©ªsÒ=\u0001\u0007\u0003Ò\u0097\u009c8fq1¿ûêÅ\u0014\u008fQZ²$Ëîx¹¡\u0083ÒM!\u0017Sâ\u0086¬\u009c@\u009au?+¶á¢\u0096gL\u001f\u0002Ì8ÎíZ£õY¼\u000erÄ'úÙ°\u009ce\u007f\u001b\u0006Ñµ\u0086l¼\u001frì(\u009eÝK\u0093Ro\bZì\u0004.Î|¹³cÚ-\u001a\u0017\u0000Â\u008b\u008c6vu!àëëÕ\u0016\u009fUJ\u00814Åþ1©¤\u0093à\u007fGJô\u00142Þc©ªsÅ\u007fyJÜ+°\u001eT@\u0096\u008aÄý\u000b'bi¢S¸\u0086=È\u008e2ÁeX¯Q\u0091¢Ûâ\u000e\"pIºêíB×Y\u0019\u009aCê¶:ø:\"¼\u0015\b_A\u0081\u0083ËÍ>(`c\u007f\nJî\u0014,Þ~©±sØ=\u0018\u0007\u0002Ò\u0087\u009c4f{1âûëÅ\u0018\u008fXZ\u0098$óîP¹ø\u0083ýM7\u0017Râ\u0085îÜÛ8\u0085úO¨8gâ\u000e¬Î\u0096ÔC_\râ÷¡ 4j?TÂ\u001e\u0081ËUµ\u0016\u007f¦(v\u0012\rÜÞ\u0086\u009bsQ=\u0014çÃÐ%\u009a0Dô\u007f\nJù\u00140Þ{©êsÓ=\u0010\u0007@Ò\u0090\u009c:f`1¨ûöÅ\t\u0098\u0005\u00ad ó)9=Nâ\u0094\u0086ÚKà\u001b5\u0099{g\u0081(Öì\u001c£<¬\t\u001fWÓ\u009d\u0099êG0t~üD¯\u0091vB¾wY)\u0093ãÖ\u0094\u0012N&\u0000§:ðï=¡\u008c[Ò\f\u0000ÆBø½²äg4\u0019b\u007fKJø\u00148Þx©¶sÛ\u0011>$\u009bz\u0012°\u0014ÇÞ\u001d»Sxi1¼ïò@\bR_É\u0095\u008d«zá)4âJ\u00ad\u0080\u0017×Èí\u0091#^y1\u008cî\bâ=Xc\u009b©Ô\u0016\u0092#?}à·¹Àk\u001a\tTÆnÄ»Qõã\u000f¡X$\u0092 ¬ÞæÜ3NM\u0007\u0087¸Ðgê-$¬~\u009d\u008bBÅ\u001f\u001f\u008c(|b3¼áö§\u0003e]\u0015\u0097Ú¡\u0097ú\u00054àN¯\u009blÕ\u001eï×9\u0098rG\u008cèê\u009bß6\u0081éK°<bæ\u0000¨Ï\u0092ÍGX\têó¨¤-n)P×\u001aÕÏG±\u000e{±,n\u0016$Ø¥\u0082\u0094wK9\u0016ã\u0085Ôu\u009e:@è\n®ÿl¡\u001ckÓ]\u009e\u0006\fÈí²¦ge)\u0017\u0013ÔÅ\u0091\u007fUJø\u0014'Þ~©¬sÎ=\u0001\u0007\u0003Ò\u0096\u009c$ff1ãûçÅ\u0019\u008f\u001bZ\u0089$Àî\u007f¹ \u0083êMk\u0017Oâ\u009a¬\u0083v\u0006A¬\u000bü5g\u0000Ê^\u0015\u0094Lã\u009e9üw3M1\u0098¤Ö\u0016,T{Ñ±Õ\u008f+Å)\u0010»nò¤Mó\u0092ÉØ\u0007Y]}¨¨æ±<;\u000b\u008eAÄ\u009fmªÀô\u001f>FI\u0094\u0093öÝ9ç;2®|\u001c\u0086^ÑÛ\u001bß%!o#º±Äø\u000eGY\u0098cÒ\u00adS÷w\u0002¢L»\u00960¡\u0086ëÎ\u0001\r4 j\u007f &×ô\r\u0096CYy[¬Îâ|\u0018>O»\u0085¿»AñC$ÑZ\u0098\u0090'Çøý²33i\u0017\u009cÂÒÛ\bP?ëu®|!I\u008d\u0017HÝ\u0007ªÄp©\u007f\nJí\u0014'Þb©¦s\u0092=\u0018\u0007BÒ\u0081\u009c(fy1¨ûöz\u0089O%\u0011àÛ¯¬xv\u00128Ê\u0002\u0084×K\u0083\r¶éè+\"yU¶\u008fßÁ\u001fû\u0005.\u0084`(\u009asÍ§\u0007ç9\rs]¦\u0098ØÉ\u00125E¥\u007fã±,ë^\u001e\u009dPÝ\u008a\u0011½÷÷á)3cq\u0096\u008eÈ×\u0002\u00074}oé¡7Ûx\u000e´@ßz\u0000¬\u0004ç\u0088\u0019;S`\u007f\nJë\u00140Þc©¡sÒ=\u0007\u0007\u0002Ò\u0089\u009c4fw1ûû±ÅR\u008f]Z\u009a$\u008aî|¹ \u0083éM,\u0017RâÛ¬Ýv\u0017A´\u000bøÕ,\u009fwj\u00844\u009bþ\u001aÈL\u0093ó]1'bò²¼Î\u0086[P^\u001b\u008aCÒv3(èâ»\u0095yO\n\u0001ß;ÚîQ ìZ¯\r#Çiù\u008a³\u0085fB\u0018RÒ\u00ad\u0085z¿6qò+\u0088Þ]\u0090\u001aJÎ}`7?é»£ªVL\b\u0003ÂÑô\u0092¯2aþ\u001bûÎn\u0080\nt`A\u0084\u001fFÕ\u0014¢Ûx²6r\fhÙã\u0097^m\u001d:\u0091ðÛÎ8\u0084<Që/ å\u0002²Û\u0088¸FN\u001c>éû§«}PJÞ\u0000\u0091ÞS\u0094\naå?¹õfÃ,\u0098\u0092V\u0012,\u0004ùß·§\u008d1[4\u0010à\u007f\nJø\u0014!Þn©êsÔ=\u001b\u0007DÒ\u0091\u009crf|1£ûìÅ\t\u008f\u001bZ\u008e$Éîr¹ \u0083éM6\u0017Xâ\u0087¬Ûv\fA¾\u000bðÕc\u009fwj\u009e\u007fbJø\u0014;Þt©¨sÒ=\u0001\u0007DÒ\u008a\u009c3EVpõ.8äe\u0093¬IÌ\u0007\u001d\r68\u0085fW¬\u0012ÛØ\u0001¤Opu0\u007fWJò\u0014{Þ}©·sÒ=\u0011\u0007XÒ\u0086\u009c)f;1©ûàÅ\u000b\u008f\\Z\u008e$Àw\u000fB£\u001cfÖ)¡¡{×5YíÖØl\u0086¯Lü;#á@¯\u0082\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007rÒ\u009d\u009cef#\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007rÒ\u009d\u009cef#1\u0092û³ÅIØ\u0091í4³½y»\u000eqÔ\u0014\u009a× \u009eu@;ïÁý\u0096f\\,bß(\u0096ýGÂ\u0010÷¿©xMLxü&,ìm\u009b¨AÅ\u000f\u00165S\u007fdJí\u0014%Þ-©\u0097sÈ=\u001b\u0007YÒ\u008c\u009c0fp1íûãÅ\u0012\u008fGZÍ$æîu¹§\u0083âM(\u0017X\u007fdJó\u00141Þ\u007f©ªsÔ=\u0011\u0007\rÒ¶\u009c\u0019f^1íûçÅ\b\u008f\\Z\u0081$Ñî=¹³\u0083âM7\u0017\u001dâ\u008d¬\u0095vS\u0011²$%zç°©Ç|\u001d\u0002SÇiÛ¼`òÏ\b\u0088_;\u00951«Þá\u008a4WJ\u0007\u0080ë×eí4#áyË\u008c[ÂC\u0018\u0085/Teu»¯\u008e\u0097»2å»/¥Xd\u0082\u000fÌÑö\u009a#Dmï\u0097°Wobß<\u0014öD\u0081\u008e[ù\u0015+/h\u007fSJÿ\u0014:Þu©ýs\u008b\u007fWJü\u0014;Þn©\u00adsÈÃMöè¨abg\u0015\u00adÏÈ\u0081\u000b»Bn\u009c 3Ú!\u008dµGíy\u00063Aæ\u0093\u007fWJò\u0014{Þf© sÏ=\u001b\u0007HÒ\u0089\u009csfd1¨ûèÅ\b\u007f\u0014\u007fWJò\u0014{Þ~© sÞ=\u0000\u0007_Ò\u0080\u007f\u0015ÆnóË\u00adBgV\u0010\u0089Êí\u0084 ¾pkò%\u0014ß^\u0088\u009bBØ|16oã \u007fCJè\u00149Þa©\u009asÅ=M\u0007\u001býrÈ×\u0096^\\J+\u0095ññ¿<\u0085lPî\u001e\u001eäY³\u0086yÇG=\rbØ¸¦òlQ;\u009e\u0001Ü\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007\u0002Ò\u0096\u009c9f~1âûâÅ\u0018\u008f[Z\u0088$×ît¹¶\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007rÒ\u009d\u009cef#1âûöÅ\u0019\u008f^Z²$Ýî%¹ã\u0083¢M\"\u0017Xâ\u009b¬Èv\u0017A´\u000böÕ\u0012\u009f}jÅ4\u0083\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007\u0002Ò\u0082\u009c2fz1ªûéÅ\u0018\u008fjZ\u009e$Áîv¹ú\u0083êM \u0017Sâ\u0090¬ßv\fA¾\u007fBJø\u0014;Þh©·sÔ=\u0016\u0007\u0002Ò\u0093\u009c?fz1µû½ÅK\u008fEZÂ$Óî\u007f¹º\u0083õM}\u0017\u000bâ\u0085\u008c\u0011¹¡çi-9Zú\u0080\u008bÎ\tô\r!Òoe\u0095\u0019Âù\b¦6F|\t©Ð×\u0093\u001d\u0011Jþpæ¾ äA\u0011Á_\u009b\u0085X²ëø´&wl5\u0099ñÇ\u009e\r\u0006;@ù\u0090Ì5\u0092¼X¨/mõ\u0015»Æ\u0081\u0086TM\u001aûà¶·o}0\u007fWJò\u0014{Þo©ªsÒ=\u0001\u0007DÒ\u0088\u009c<fr1¨û«Å\u001f\u008f@Z\u0084$Éîy¹û\u0083ëM,\u0017Sâ\u0092¬Èv\u0017A\u00ad\u000bçÕ$\u009fkj\u0089\u0003\u008f6\u0018hÚ¢\u0094ÕA\u000f?Aú{ë®và\u008e\u001aÈ\u007fWJò\u0014{Þo©°sÔ=\u0019\u0007IÒË\u009c9f|1¾ûõÅ\u0011\u008fTZ\u0094$\u008bît¹±soFÆ\u0018\u0018ÒG¥Ö\u007fLJó\u0014<Þy©ësÎ=\u0003\u0007NÒË\u009c,fp1 ûðÅP\u008fEZ\u009f$Êîm¹¦s\u0084F(\u0018èÒ¨¥;\u007f\u00051Ò\u000bÓÞX\u0090ìj¬=s÷>ÉÈ\u0083\u009cVN\u007fTJø\u00148Þx©ësÎ=\u0013\u0007\u0003Ò\u0083\u009c<f~1¨ûÚÅ\u001e\u008fTZ\u0080$Àîo¹´\fg9Ëg\u000b\u00adKÚØ\u0000ýN t0¡ºï\r\u0015BB¡\u0088Ò¶+üh)\u00adWÿ\u009dZÊ\u009f^\u0019k¼55ÿ(\u0088îR\u0081\u001cU&\u0006óÇ½=G:\u0010íÚ¯äA®\u0014{Ê\u0005\u008fÏ}\u0098ê¢¦lf6\u0006Ãß®\u0014\u009b±Å8\u000f,xé¢\u0091ìBÖ@\u0003×M{·;àû*è\u0014_^\u0000\u008bÊõ¹?0h÷R£\u009cc\u0088Ä½aãè)ñ^2\u0084CÊÈðÜ%\u0003k§\u0091êÆ:\f82\u0088xÏ\u00ad\u0010ÓQ\u0019ëN4tnº¤àÇ\u0015\b[J\u007fWJò\u0014{Þ}©·sÒ=\u0011\u0007XÒ\u0086\u009c)f;1¯ûðÅ\u0014\u008fYZ\u0089$\u008bî{¹¼\u0083ãM\"\u0017Xâ\u0087¬Ýv\u0017A´\u000bûÕ9\u007fWJò\u0014{Þ~©¼sÎ=\u0001\u0007HÒ\u0088\u009csfw1¸ûìÅ\u0011\u008fQZÃ$Ãît¹»\u0083êM \u0017Oâ\u0085¬ßv\fA³\u000báÉ³ü\u0016¢\u009fh\u009a\u001fXÅ*\u008bå±¬dl*æÐ\u0094\u0087QM\u0015s·9³ì|\u0092(X\u0095\u000fU5GûÇ¡°T\u007f\u001a.Àä÷K½\u0001cÛ)\u0088Üw\u0082%\u007fWJò\u0014{Þ{© sÓ=\u0011\u0007BÒ\u0097\u009csfw1¸ûìÅ\u0011\u008fQZÃ$Ãît¹»\u0083êM \u0017Oâ\u0085¬ßv\fA³\u000báãºÖ\u001f\u0088\u0096B\u00965Mï>¡ü\u009b¯Nz\u0000ïú\u009c\u00adLg\u0003Yý\u0013öÆb¸=r\u0099%T\u001f\u0004Ñ\u0086\u008b¶~q0.êïÝU\u0097\nIÐ\u0003\u009aöy¨6bô\u007f\u009dRÇgs¬Ó\u007f\f\u007f\nJù\u00140Þ{©êsÌ=\u0010\u0007@Ò\u0090\u009c\u0002fe1¤ûõÅ\u0018\u007f\nJù\u00140Þ{©êsÎ=\u001a\u0007NÒ\u008e\u009c8fa1âûçÅ\u001c\u008fFZ\u0088$Çî|¹»\u0083éM\u001a\u0017Zâ\u0090¬Ãv\u001cA¹Ó\næù¸0r{\u0005êßÎ\u0091\u001a«N~\u008e08Êa\u009dâWâi\u0018#[ö\u0094\u0088Á£à\u0096\u0013ÈÚ\u0002\u0091u\u0000¯$áðÛ¤\u000ed@Òº\u008bí\b'\u001e\u0019òS²\u0086rø+\u007f\nJî\u0014,Þ~©êsÌ=\u0010\u0007@Ò\u0090\u009c\u0002fa1¿ûäÅ\u001e\u008fP\u007f\nJî\u0014,Þ~©±sØ=\u0018\u0007\u0002Ò\u0089\u009c4fw1âûéÅ\u0014\u008fWZ\u008e$úîp¹´\u0083áM)\u0017Râ\u0096¬òv\u0001A¸\u000b÷Õ8\u009fbj¢4Äþ\bÈH\u0093è]{'~òª\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒº\u009c:fe1¾\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒº\u009c)f|1 ûà÷-ÂÞ\u009c\u0017V\\!Íûéµ=\u008fiZ©\u0014\u001fîF¹ÅsÀM)\u0007fÒ¬¬ífV1\u0096\u000bÏÅ\u0010\u009f~\u007f\nJî\u0014,Þ~©±sØ=\u0018\u0007\u0002Ò\u0089\u009c4fw1âûéÅ\u0014\u008fWZ\u008f$Öîi¹³\u0083âM)\u0017Yâ\u0090¬ßv:A·\u000bûÕ$\u009f+j\u008e4Ú\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒ\u0084\u009c>fv1¨oÙZ*\u0004ãÎ¨¹9c\f-Õ\u0017\u008aÂQ\u008c÷v´!q¶B\u0083±Ýx\u00173`¢º\u0097ôNÎ\u0011\u001bÀUp¯:øë\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒ\u008a\u009c/f|1¨\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒ\u0093\u009c0ff1ªÜié\u009a·S}\u0018\n\u0089Ð¼\u009ee¤:qö?YÅ\u0017\u0092ÇX\u0096f}\u007f\nJù\u00140Þ{©êsß=\u0006\u0007YÒº\u009c4fx1¨\u007f\nJù\u00144Þy©¤s\u0092=\u0011\u0007BÒ\u0092\u009c3fy1¢ûäÅ\u0019\u008fFZÂ$\u008bîe¹·\u0083¢M'\u0017Nâ\u0081¬Æ\u007f\nJð\u0014;Þy©êsÊ=\u001c\u0007CÒ\u0081\u009c2fb1¾ûªÅ?\u008fFZ\u0099$öîu¹´\u0083ÿM \u0017Yâ³¬Âv\tA¹\u000bðÕ?\u007f\nJí\u0014'Þb©¦s\u0092=\u001c\u0007BÒ\u0095\u009c2fg1¹ûö\u0081É´'êï ñW#\u007f\nJí\u0014'Þb©¦s\u0092=\u0006\u0007HÒ\u0089\u009c;f:1 ûäÅ\r\u008fF\u007fBJï\u00144Þa©©sÒ=\u0016\u0007\u0003Ò\u0082\u009c2fy1©ûãÅ\u0014\u008fFZ\u0085$\u008bîn¹º¶k\u0083ÖÝ\u0015\u0017h`«ºÚô\u0004ÎP\u001b¥U\f¯CøÁ2Ô\f0½3\u0088ÁÖ\u0018\u001cWkÓ±éÿ)Åp\u0010µ^\u0005¤só\u00979Ó\u0007 Mi\u0098·æï,\n{\u0094AÙ\u008f\u0010\u007fGJñ\u0014 Þh©¶sÉ=\u0014\u0007NÒ\u008e\u009c. °\u0095BË\u009b\u0001ÔvP¬jâ Øâ\r1C\u0093¹ÜÙrì\u0081²Lx\u0001\u000fÜÕê\u009bi¡:tê:KÀ\u0001\u0097Ú]\u009cca)>üº\u0082óH\u0001\u001fÝ%Úë\\±5Dý\n¦Ð3çÝ\u00ad\u0080sY\u007f\nJí\u0014'Þb©¦s\u0092=\u0016\u0007]Ò\u0090\u009c4f{1«ûê¼n\u0089þ×5\u001dej¯°Øþ\nÄIq>DÍ\u001a\u0000ÐM§\u0090}¦3,\tpÜ¢\u0092\nh\u000e?\u0089õÃË&\u0081gT°*ýàL·\u0092\u008d\u0096C\u0012\u0019|ì³¢¶xaOÆ\u0005ÂÛ\u0016\u0091\\dç:ìð0Ær\u009dÛS\u000e)Oü\u0098²û\u00885^7\u0015¼ë\f¡Lt\u008cJØ\u0000$Öd".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
                    f28516d = cArr;
                    f28517e = -3093755379613807971L;
                }

                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:4:0x002d). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String a(byte r6, byte r7, byte r8) {
                    /*
                        int r8 = 106 - r8
                        int r7 = r7 * 2
                        int r7 = r7 + 4
                        int r6 = r6 * 4
                        int r0 = 1 - r6
                        byte[] r0 = new byte[r0]
                        r1 = 0
                        int r6 = 0 - r6
                        byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.f28522j
                        if (r2 != 0) goto L18
                        r8 = r7
                        r4 = r1
                        r3 = r2
                        r2 = r6
                        goto L2d
                    L18:
                        r3 = r1
                    L19:
                        byte r4 = (byte) r8
                        r0[r3] = r4
                        int r4 = r3 + 1
                        if (r3 != r6) goto L26
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r1)
                        return r6
                    L26:
                        r3 = r2[r7]
                        r5 = r8
                        r8 = r7
                        r7 = r3
                        r3 = r2
                        r2 = r5
                    L2d:
                        int r7 = -r7
                        int r7 = r7 + r2
                        int r8 = r8 + 1
                        r2 = r8
                        r8 = r7
                        r7 = r2
                        r2 = r3
                        r3 = r4
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.a(byte, byte, byte):java.lang.String");
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0180  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0181  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void b(char r27, int r28, int r29, java.lang.Object[] r30) {
                    /*
                        Method dump skipped, instructions count: 396
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.b(char, int, int, java.lang.Object[]):void");
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:4:0x002a). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void d(short r6, byte r7, short r8, java.lang.Object[] r9) {
                    /*
                        int r8 = r8 * 4
                        int r8 = r8 + 4
                        int r6 = 99 - r6
                        int r7 = r7 * 3
                        int r7 = r7 + 1
                        byte[] r0 = new byte[r7]
                        byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.f28520h
                        r2 = 0
                        if (r1 != 0) goto L15
                        r3 = r7
                        r6 = r8
                        r4 = r2
                        goto L2a
                    L15:
                        r3 = r8
                        r8 = r6
                        r6 = r3
                        r3 = r2
                    L19:
                        int r4 = r3 + 1
                        byte r5 = (byte) r8
                        r0[r3] = r5
                        if (r4 != r7) goto L28
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r2)
                        r9[r2] = r6
                        return
                    L28:
                        r3 = r1[r6]
                    L2a:
                        int r3 = -r3
                        int r8 = r8 + r3
                        int r8 = r8 + 6
                        int r6 = r6 + 1
                        r3 = r4
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.d(short, byte, short, java.lang.Object[]):void");
                }

                public static void f() {
                    f28520h = new byte[]{10, -17, -106, -61, -6, 5, -3};
                    f28521i = 59;
                }

                public static void i() {
                    f28522j = new byte[]{9, 50, -90, 103};
                }

                /* JADX WARN: Can't wrap try/catch for region: R(37:153|154|(1:156)|157|158|(3:160|(1:162)(1:339)|163)(1:340)|164|165|(1:167)|168|(5:170|(1:172)|173|174|(20:176|177|178|(1:180)|181|(1:183)(4:293|(1:295)|296|297)|184|(1:292)(5:188|(8:191|192|(1:194)(1:289)|195|196|(2:287|288)(3:198|(5:200|(1:202)|203|204|(3:206|207|(2:282|283)(0))(1:284))(1:286)|285)|209|189)|290|291|210)|211|(1:(4:213|(5:215|(8:219|220|221|222|223|(1:225)(1:271)|226|(2:228|229)(2:269|270))|276|277|270)|278|279)(2:280|281))|230|231|232|(7:234|(4:236|237|238|239)(1:265)|241|242|(2:244|245)|246|(7:248|249|250|251|(1:253)|254|255))|267|250|251|(0)|254|255))(1:338)|298|(10:301|302|(1:304)(1:331)|305|306|(1:330)(7:310|(5:312|313|(1:315)(1:328)|316|317)(1:329)|322|(1:324)(1:327)|325|326|321)|319|320|321|299)|332|333|(1:335)(1:337)|336|177|178|(0)|181|(0)(0)|184|(1:186)|292|211|(2:(0)(0)|279)|230|231|232|(0)|267|250|251|(0)|254|255) */
                /* JADX WARN: Code restructure failed: missing block: B:240:0x359a, code lost:
                
                    if (r6.isFile() != false) goto L395;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:266:0x35a3, code lost:
                
                    if (r6.isFile() != false) goto L395;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:268:0x3601, code lost:
                
                    r1 = ~(r62 & 151);
                    r3 = r62 | 151;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:318:0x278c, code lost:
                
                    if ((r6 | (r10 & (((r11 | ((~(r12 | (-746081871))) | 1367674881)) * 520) + (((r14 | r11) * (-1040)) + r13)))) != 0) goto L266;
                 */
                /* JADX WARN: Removed duplicated region for block: B:111:0x1196 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:115:0x127d  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x135c  */
                /* JADX WARN: Removed duplicated region for block: B:136:0x15c8  */
                /* JADX WARN: Removed duplicated region for block: B:149:0x16f9 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:153:0x17dc  */
                /* JADX WARN: Removed duplicated region for block: B:180:0x28d3 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:183:0x2917  */
                /* JADX WARN: Removed duplicated region for block: B:213:0x339a  */
                /* JADX WARN: Removed duplicated region for block: B:234:0x357b  */
                /* JADX WARN: Removed duplicated region for block: B:253:0x3653 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:280:0x34c2 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:293:0x291a A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:341:0x3725  */
                /* JADX WARN: Removed duplicated region for block: B:343:0x16dc A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:348:0x1522  */
                /* JADX WARN: Removed duplicated region for block: B:349:0x1284  */
                /* JADX WARN: Removed duplicated region for block: B:371:0x1118 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:373:0x0eda  */
                /* JADX WARN: Removed duplicated region for block: B:374:0x0db8  */
                /* JADX WARN: Removed duplicated region for block: B:376:0x0b79 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:381:0x097b  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x07a3 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0962  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x0985  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x0a57  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0bca A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0c0e  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x0cd4 A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:85:0x0db5  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0e4c A[Catch: all -> 0x37a5, TryCatch #3 {all -> 0x37a5, blocks: (B:6:0x00d1, B:8:0x00de, B:9:0x012b, B:21:0x0297, B:23:0x02a4, B:24:0x02e8, B:30:0x04f6, B:32:0x0503, B:33:0x0542, B:39:0x079d, B:41:0x07a3, B:42:0x07db, B:60:0x0a59, B:62:0x0a66, B:63:0x0aa7, B:70:0x0bbd, B:72:0x0bca, B:73:0x0c03, B:79:0x0cc5, B:81:0x0cd4, B:82:0x0d0d, B:87:0x0e3f, B:89:0x0e4c, B:90:0x0e84, B:97:0x1095, B:99:0x10a2, B:100:0x10e1, B:109:0x1187, B:111:0x1196, B:112:0x11d1, B:123:0x140d, B:125:0x141a, B:126:0x145d, B:137:0x15d2, B:139:0x15df, B:140:0x1623, B:147:0x16f3, B:149:0x16f9, B:150:0x173a, B:154:0x17e7, B:156:0x17f8, B:157:0x1838, B:165:0x1937, B:167:0x1944, B:168:0x1981, B:170:0x198a, B:172:0x19a3, B:173:0x19e3, B:178:0x28c6, B:180:0x28d3, B:181:0x290e, B:192:0x2e6d, B:194:0x2e7a, B:195:0x2ec5, B:251:0x3646, B:253:0x3653, B:254:0x3692, B:200:0x2fbd, B:202:0x2fca, B:203:0x3008, B:293:0x291a, B:295:0x2934, B:296:0x2975, B:302:0x260d, B:304:0x261a, B:305:0x2666, B:313:0x268b, B:315:0x269b, B:316:0x26dd, B:385:0x067a, B:387:0x0687, B:388:0x06c1, B:394:0x0712, B:396:0x071f, B:397:0x075d, B:410:0x03a1, B:412:0x03ae, B:413:0x03e8), top: B:5:0x00d1 }] */
                /* JADX WARN: Removed duplicated region for block: B:93:0x0ec8  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x1093  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.Object[] vD14832N6715(android.content.Context r61, int r62, int r63, int r64) {
                    /*
                        Method dump skipped, instructions count: 14254
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.wB2645$2.vD14832N6715(android.content.Context, int, int, int):java.lang.Object[]");
                }

                public final Location e(SafeWithTimeoutProContext safeWithTimeoutProContext) {
                    Object obj;
                    Location location;
                    int i29 = f28518f;
                    f28519g = (((i29 | 109) << 1) - (i29 ^ 109)) % 128;
                    getAutofillType getautofilltype2 = (getAutofillType) D3.c(new Object[]{D3.this}, 213583762, B1.a.b(), B1.a.b(), B1.a.b(), -213583761, B1.a.b());
                    getautofilltype2.getClass();
                    int i30 = getAutofillType.f28103f + 5;
                    getAutofillType.f28104g = i30 % 128;
                    if (i30 % 2 != 0 ? Build.VERSION.SDK_INT < 30 : Build.VERSION.SDK_INT < 68) {
                        location = (Location) getAutofillType.d(new Object[]{getautofilltype2}, H.b(), -1371921480, H.b(), 1371921485, H.b(), H.b());
                        getAutofillType.f28103f = (getAutofillType.f28104g + 37) % 128;
                    } else {
                        ArrayList c2 = getautofilltype2.c();
                        Iterator it = getAutofillType.f28102e.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                getAutofillType.f28104g = (getAutofillType.f28103f + 89) % 128;
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (c2.contains((String) obj)) {
                                int i31 = (getAutofillType.f28104g + 53) % 128;
                                getAutofillType.f28103f = i31;
                                getAutofillType.f28104g = (i31 + 9) % 128;
                                break;
                            }
                        }
                        String str = (String) obj;
                        if (str != null) {
                            int i32 = getAutofillType.f28104g + 107;
                            getAutofillType.f28103f = i32 % 128;
                            if (i32 % 2 != 0) {
                                getautofilltype2.b(str);
                                throw null;
                            }
                            location = getautofilltype2.b(str);
                        } else {
                            int i33 = getAutofillType.f28104g;
                            int i34 = (i33 & 99) + (i33 | 99);
                            getAutofillType.f28103f = i34 % 128;
                            if (i34 % 2 != 0) {
                                throw null;
                            }
                            location = null;
                        }
                        getAutofillType.f28104g = (getAutofillType.f28103f + LocationRequest.PRIORITY_NO_POWER) % 128;
                    }
                    safeWithTimeoutProContext.getClass();
                    SafeWithTimeoutProContext.a();
                    int i35 = ~C2003t1.a();
                    int i36 = ~((i35 & (-1800249921)) | (i35 ^ (-1800249921)));
                    int i37 = (69227657 | i36) * (-970);
                    int i38 = (((-198217869) | i37) << 1) - (i37 ^ (-198217869));
                    int i39 = (i38 ^ 1396867072) + ((1396867072 & i38) << 1);
                    int i40 = -(-(((i36 & (-1869477578)) | ((-1869477578) ^ i36)) * 970));
                    int i41 = (i39 ^ i40) + ((i40 & i39) << 1);
                    int a2 = C2003t1.a();
                    int i42 = ~a2;
                    int i43 = (-673237946) - (~(((~(((-1529742001) & i42) | ((-1529742001) ^ i42))) | (~(((-901312454) & a2) | ((-901312454) ^ a2)))) * 1900));
                    int i44 = ~((i42 ^ 901312453) | (i42 & 901312453));
                    int i45 = ~(1529742000 | a2);
                    int i46 = ((i44 & i45) | (i44 ^ i45)) * (-950);
                    int i47 = ((i43 | i46) << 1) - (i43 ^ i46);
                    int i48 = -(-(((~(a2 | 901312453)) | (~((i42 & 1529742000) | (i42 ^ 1529742000)))) * 950));
                    if (i41 > (i47 ^ i48) + ((i48 & i47) << 1)) {
                        return location;
                    }
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Location invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
                    int i29 = f28519g;
                    int i30 = (i29 ^ 47) + ((i29 & 47) << 1);
                    f28518f = i30 % 128;
                    SafeWithTimeoutProContext safeWithTimeoutProContext2 = safeWithTimeoutProContext;
                    if (i30 % 2 == 0) {
                        return e(safeWithTimeoutProContext2);
                    }
                    e(safeWithTimeoutProContext2);
                    throw null;
                }
            }, 6, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char alpha = (char) (40619 - Color.alpha(0));
                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 52;
                int doubleTapTimeout = 222 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(alpha, keyRepeatDelay, doubleTapTimeout, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            Location location = (Location) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr2), null);
            int i29 = f27052h + 103;
            f27051g = i29 % 128;
            if (i29 % 2 == 0) {
                return location;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final Location b(long j10) {
        try {
            Object[] objArr = {Long.valueOf(j10), r0, r0, new C3(this, j10), 6, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 40619);
                int tapTimeout = 52 - (ViewConfiguration.getTapTimeout() >> 16);
                int resolveSizeAndState = 222 - View.resolveSizeAndState(0, 0, 0);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(minimumFlingVelocity, tapTimeout, resolveSizeAndState, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            Location location = (Location) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), null);
            int i10 = f27052h + 17;
            f27051g = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 10 / 0;
            }
            return location;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
