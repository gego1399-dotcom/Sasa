package com.fingerprintjs.android.fpjs_pro_internal;

import a.AbstractC1046a;
import android.content.Context;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.WorkSource;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/getAutofillType;", "", "d", "setPivotYN16904"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class getAutofillType {

    /* renamed from: d, reason: collision with root package name */
    private static final setPivotYN16904 f28101d = new setPivotYN16904(null);

    /* renamed from: e, reason: collision with root package name */
    public static final List f28102e = CollectionsKt.listOf("gps", "network", "passive");

    /* renamed from: f, reason: collision with root package name */
    public static int f28103f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f28104g = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f28105a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f28106b;

    /* renamed from: c, reason: collision with root package name */
    public final Geocoder f28107c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/getAutofillType$setPivotYN16904;", "", "", "", "vD14832N6715", "Ljava/util/List;", "component9"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class setPivotYN16904 {

        /* renamed from: a, reason: collision with root package name */
        public static final char[] f28108a;

        /* renamed from: b, reason: collision with root package name */
        public static final long f28109b;

        /* renamed from: c, reason: collision with root package name */
        public static int f28110c;

        /* renamed from: d, reason: collision with root package name */
        public static int f28111d;

        /* renamed from: e, reason: collision with root package name */
        public static final byte[] f28112e = null;

        /* renamed from: f, reason: collision with root package name */
        public static final byte[] f28113f = null;

        static {
            e();
            d();
            f28110c = 0;
            f28111d = 1;
            char[] cArr = new char[2156];
            ByteBuffer.wrap("Øñ¶a\u0005\r\u00949c\u009dòþA\u0093ßO®b=\u000b\u008c9\u001bÄêòy\u009e×E¦o5\n\u0084'\u0013Ýâìq±Ïv^\u007f-\u0003¼7\u000bÞ\u009a\u0085\u007f\n\u0011\u009a¢ö3ÂÄfU\u0005æhx´\t\u0099\u009að+Â¼?M\tÞep¯\u0001\u0099\u0092å#Ë´\u001cE\u0000ÖIh ù\u0094\u008aü\u001bÉuû\u001bk¨\u000793Î\u0097_ôì\u0099rE\u0003h\u0090\u0001!3¶ÎGøÔ\u0094z]\u000bx\u0098\n)<\u007f\n\u0011\u008d¢ê3ÇÄfU\u000fæhx¼\t\u0088\u009aú+Î¼cM\u0006ÞUp³\u0001\u0094\u0092ó#Ç´0E\fÖfh°ù\u0096\u008aü\u001bÙ¬#=iÎE(ûFjõ\u0016d&\u0093\u0097\u0002÷±\u0091/\u0007^|Í\u0015|5ëÍê\u0015\u0084\u00847ø¦ÈQyÀ\u000esqíª\u009cÌ\u000fù¾Æ)<Ø\u000e\u008aÄäCW9Æ\u00191æ Þ\u0013\u00ad\u008d9üao\u001eÞ(Ií¸Ù+\u0091\u0085Uô_g/Ö\u0001\u007f\n\u0011\u009a¢ò3ÀÄ(UMæ)x»\t\u008d\u009aã+Â¼\"M\u0007ÞU\u007fW\u0011\u0091¢½3ÖÄ&U\ræsxö\t\u008f\u009aó+Ï¼>M\u000eÞSp»\u0001¯\u0092û#Ë´7E;Ö]h¼ù\u0084\u008a¹\u0014,zêÉÆX\u00ad¯]>v\u008d\b\u0013\u008dbôñ\u0088@´×E&uµ(\u001bÀjÔù\u0080H°ßL.@½&\u0003Ç\u0092ÿáÁáf\u008fá<\u0086\u00ad«ZQËkx\u0006æ\u009b\u0097ý\u0004\u0093µ¥\"\u000fÓa@?îÑ\u009fò\f\u009b½ì*\\Ûg\u007fG\u0011\u0097¢ô3ÚÄ&U\u001a\u001d\u008bs\fÀkQF¦¼7\u0086\u0084ë\u001avk\u001eø~IDÞâ/\u008e¼Þ\u00123c\u0004ðBAbÖï'\u008b´Ý\n>\u009b\u0003è$yOÎ¨_ô¬É\u0002\"\u0093\u0004àbý \u0093§ À±íF\u0017×-d@úÝ\u008bµ\u0018Õ©ï>IÏ%\\uò\u0098\u0083¯\u0010é¡É6DÇ>Taê\u0097{\u00ad\u009dìók@\fÑ!&Û·á\u0004\u008c\u009a\u0011ëwx\u0019É/^\u0085¯ë<µ\u0092[ãxp\u0016Á%VÐ§Ô4\u0092\u008aD\u001bch\u0001ù;N\u008eß\u008e,µ\u007f\n\u0011\u009a¢ö3ÂÄfU\fæbxµ\t\u0088\u009añ+Þ¼)M\u0012ÞNUó;5\u0088\u0019\u0019rî\u0098\u007f¯ÌÏR\u0018#w°Z\u0001`\u0096\u009bg±\u007fK\u0011\u009b¢ò3ÇÄ,ULæix½\t\u0089\u007f\n\u0011\u008e¢á3ÛÄ*UMæax±\t\u0091\u009aó+Ø¼5M\u0012ÞNpº\u0001\u009d\u0092æ\u0007»ikÚ\u000eK1¼Ê-ô\u007fy\u0011¿rØ\u001c\u001e¯2>KÉ´X\u0082ëìu\"\u0004\u0011\u0097m&\n±®@\u008fÓÛ}%\f\u0019\u009f{.B¹¸H\u009eÛÄe8ô\n\rscªÐÌAü\u007fU\u0011\u009b¢á3ÇÄ U\u0011æsxö\t\u008e\u009aï+Ø¼bM\u0003Þ^pñ\u0001\u0094\u0092ð#Ì´6E\u0003Ö\u0017hµù\u0087\u008aý\u001b\u0083¬ =zÎW`´ñµ\u0082è\u0013Ð¤05AÆAX±é\u0087zæ\u000bÂ\u009c\n-x¾D\u0004^j\u0090ÙêHÌ¿+.\u001a\u009dx\u0003ýr\u0085áäPÓÇi6\b¥U\u000búz\u009féûXÇÏ=>\b\u00ad\u001c\u0013¾\u0082\u008cñö`\u0088×+Fqµ\\\u001b¿\u008a¾ùãhÛß;NJ½N#º\u0092\u008c\u0001ípÃç\u0001\u007fU\u0011\u009b¢á3ÇÄ U\u0011æsxö\t\u008e\u009aï+Ø¼bM\u0003Þ^pñ\u0001\u0094\u0092ð#Ì´6E\u0003Ö\u0017h ù\u0098\u008a¦\u001bÎ¬7=r\u0091Rÿ\u009cLæÝÀ*'»\u0016\bt\u0096ñç\u0089tèÅßRe£\u00040Y\u009eöï\u0093|÷ÍËZ1«\u00048\u0010\u0086§\u0017\u009fd¡õÆB Ó\u007f\u007fU\u0011\u009b¢á3ÇÄ U\u0011æsxö\t\u008e\u009aï+Ø¼bM\u0003Þ^pñ\u0001\u0094\u0092ð#Ì´6E\u0003Ö\u0017h ù\u0098\u008a¦\u001bÀ¬%=x2\u0015\\Ûï¡~\u0087\u0089`\u0018Q«35¶DÎ×¯f\u0098ñ\"\u0000C\u0093\u001e=±LÔß°n\u008cùv\bC\u009bW%à´ØÇæV\u0080áhp8¯>Áñr\u0091ã¡\u0014W\u0085iµ¯Û+hDù~\u000e\u008f\u009fè,Ï²\u0012Ã<PFábv\u008c\u0087·\u007fS\u0011\u009c¢ü3ÌÄ.U\u0017æbx«\t\u0089ê\n\u0084\u008d7ê¦ÇQ=À\u0007sjí÷\u009c\u009b\u000fä¾Ê)!Ø\u0004KMå°\u0094\u0082\u0007þ¶\u0081!4Ð\rCWý¶l\u0098\u001fÿ\u008eÞ9k¨h[Eõ¢d\u009e\u0017ê\u0086Í1\u001a mSVÍ¦|\u009fïç\u009eÕ\tV¸w+WÅ¹4AZÃé½x\u0091\u008ff\u001eF\u00ad>3¼BÚÑ´`\u0082÷1\u0006\u001e\u0095^;üJÌÙñh\u0084ÿ}\u000eK\u009d\u001b#ö²\u0092Á³P\u0094çdv=\u0085\u0016+èºØÉêX\u009cïg~;\u008d\u001c\u0013ð¢Õ1º@Â×@f9PS>Ñ\u008d¯\u001c\u0083ëtzTÉ,W®&Èµ¦\u0004\u0090\u0093#b\fñL_î.Þ½ã\f\u009f\u009bmj^ù\u000fGæÖÞ¥¾4\u0087\u0083z\u00120áKOÿÞÚ\u00ad¸<\u009d\u008bs\u001a0é\u0019w£ÆÃU´\u007f\n\u0011\u008d¢ê3ÇÄ=U\u0007æjx÷\t\u0091\u009aÿ+É¼zMUÞ\u0015p¼\u0001\u009c\u0092ú#Û´'E;ÖXh»ù\u0093\u008aä\u001bò¬/=uÎH`´ñ\u0098\u0082é\u0013Á¤&5{Æ\u001eX·é\u0099zò\u000b\u0089\u009c\u000b-r\u007f\n\u0011\u009b¢ç3×ÄfU\u000bæix±\t\u0089\u009a¹+Â¼\"M\bÞNpñ\u0001\u0093\u0092ù#Á´6E\u0000ÖJh·ù\u0085\u008aþ\u001bÄ¬%=~Î\u0012`£ñ\u0089ö\u009b\u0098b+\u0004º4MÝÜôo\u008añH\u0080k\u0013\u0001\u007fP\u0011\u0090¢ø3ÚÄ&U\u0015æi*³Dc÷\u0014f.\u0091Ñ\u0000þ³\u0087-@?¨QnâBs;\u0084Ä\u0015ò¦\u009c8RIaÚ\u001dkzü×\rû\u009e³0IAlÒ\u000f\u007fS\u0011\u009c¢ü3ÌÄqUTæw\u007fB\u0011\u009b¢ý3ÑÄ;U\u000bædÒ\u009b¼B\u000f$\u009e\biâøÒK½Õ^¤\\7w\u0086D\u007fB\u0011\u009b¢ý3ÑÄ;U\u000bædx\u0087\t\u0085\u009a®+\u009d¼\u0013MWÞ\u000e>°PvãZr#\u0085Ü\u0014ê§\u00849JHyÛ\u0005jbýÆ\fé\u009f¹1]@{·½Ùqj\u0013\u0089kç¸TÍÅó2\u0003£=\u0010C\u008e\u0081]c3\u0089\u0080ä\u0011\u0093æ\u001cw\u0010ÄnZ«+\u0093¸ü\tÉ\u009eko\u0000üRRª#×°Ñ\u0001Á\u00966g\fôSJ°\u0099\u008c÷xD\u001fÕ.\"Î³ã\u0000\u008b\u009e\u0010ïF|:Í\bZ\u0084«ë8§\u0096^çtt\tÅfRÍ£ã0£\u008e\u001a\u001fglXýs\u0096Úø.KIÚx-\u0098¼µ\u000fÝ\u0091Fà\u0010slÂ^UÒ¤½7ñ\u0099\bè\"{_Ê0]\u009b¬µ?õ\u0081L\u00101c\u000eò%E§Ô\u0093'¶\u007fW\u0011\u0091¢½3ÜÄ(U\u0010æcx¯\t\u009c\u009aä+Î\u007fB\u0011\u0091¢ÿ3ÐÄ/U\u000bætx°Éð§?\u0014_\u0085orÒã÷b©\fa¿\u0003.)ÙßHéØ5¶ó\u0005ß\u0094¦cYòoA\u0001ßÏ®ü=\u0080\u008cç\u001bLêqy9×Ó¦ö\u007fW\u0011\u0091¢½3ßÄ,U\u0010æix½\t\u0091\u009a¸+Ú¼)M\fÞO\u007f\u0014\u007fW\u0011\u0091¢½3ÇÄ,U\u0001ærxª\t\u0098és\u001c,rêÁÆP\u00ad§G6p\u0085\u0010\u001bÇj¨ù\u009dH¢ßX.~½4\u0013ÇbÿFò(:\u009bN\niý§l«ß\u008eA_\u007fW\u0011\u0091¢½3ÖÄ<U\u000bækx¼\tÓ\u009að+Â¼\"M\u0006Þ_p\u00ad\u0001\u0080\u0092ç#Ç´-E\u0010\u007fB\u0011\u009b¢ý3ÑÄ;U\u000bædx÷\t\u008e\u009aò+À¼cM\u0006Þ_p±\u0001\u0095\u0092ç#Ç´ \u007fB\u0011\u009b¢ý3ÑÄ;U\u000bædx\u0087\t\u0085\u009a®+\u009d¼cM\u0012Þ^p´\u0001¯\u0092í#\u0096´uEKÖ^h·ù\u0099\u008aí\u001bß¬/=xÎc`©ñÒ\u0082¹6nX·ëÑzý\u008d\u0017\u001c'¯H1Û@¶ÓÕbèõ\u0007\u0004!\u0097s9¬H¯ÛÝjéý@\f/\u009fp!\u0090°¾ÃÖRèå\t\u007fB\u0011\u009b¢ý3ÑÄ;U\u000bædx÷\t\u008b\u009aô+Ä¼4MYÞ\fp¯\u0001ß\u0092ã#Ì´,E\u001cÖ\u0001häù\u0087\u007fB\u0011\u0091¢ü3ÓÄ%U\u0007æ(x«\t\u0099\u009aý+ô¼+M\u0011ÞRp°\u0001\u009e\u0092ð#ñ´;E\\Ö\u000fhýù\u0090\u008aí\u001bÃ¬#=iÎU`²ñµ\u0082÷\u0013\u0098¤sßM±\u008b\u0002§\u0093Ìd<õ\u0017FiØ®©\u0088:í\u008bÕ\u001c3í\t\u007fW\u0011\u0091¢½3ÖÄ&U\ræsx±\t\u0090\u009a÷+Ì¼)MOÞXpª\u0001\u0099\u0092ù#Ê´mE\u0002ÖPh¼ù\u0090\u008aí\u001bß¬6=iÎU`¿ñ\u009e\u001bõu\u0001ÆfWW ·1\u009a\u0082ò\u001cdm\u0014þ?O\f\u007fW\u0011\u0091¢½3ÖÄ<U\u000bækx¼\tÓ\u009aò+Â¼?M\u0011ÞVp¾\u0001\u0089\u0092»#Ç´'\u007fQ\u0011\u009b¢à3ÀÄdBû,'\u009fM\u000ewùÐh¦ÛÆE\f4d§P\u0016y\u0081\u0096p£ã M\u0018<5¯M\u001ei\u0089\u0087\u007fT\u0011\u009b¢þ3ÁÄgU\næpxö\t\u0090\u009a÷+Â¼\"M\nÞ_p¦\u0001\u0083\u007fT\u0011\u009b¢þ3ÁÄgU\u0011æaxö\t\u009b\u009a÷+À¼)M>ÞYp¾\u0001\u009d\u0092ð#Ü´\"·qÙ¾jÛûä\fB\u009d4.D°ÓÁ´RÐãêt6\u0085 \u0016z¸\u0094É¦ZÙëÿ|\u001fÐf¾ \r\u008c\u009cîk\u001dú!IX×\u008c¦ 5\u0089\u0084û\u0013\u0013â4qyß\u0081®¨=À\u008c±\u001b\u0003ê0yeÇ\u0096V¢\u007fW\u0011\u0091¢½3ÖÄ&U\ræsxö\t\u008c\u009aó+Æ¼9MOÞ[p©\u0001\u0094\u0092Ê#À´\"E\tÖ\\\u007fW\u0011\u0091¢½3ÛÄ-U\u000fæ)xº\t\u0088\u009aÿ+Ç¼(MOÞ\\p¶\u0001\u009e\u0092ò#Ë´1E\u0014ÖKh»ù\u0099\u008aü\u007fW\u0011\u0091¢½3ÄÄ;U\ræcx\u00ad\t\u009e\u009aâ+\u0085¼.M\u0014ÞSp³\u0001\u0094\u0092»#È´*E\nÖ^h·ù\u0085\u008aø\u001bß¬/=uÎH\u007fW\u0011\u0091¢½3ÇÄ0U\u0011æsx½\t\u0090\u009a¸+É¼9M\bÞVp»\u0001Þ\u0092ó#Ç´-E\u0003Ö\\h ù\u0087\u008aú\u001bÄ¬(=o\u007fW\u0011\u0091¢½3ÇÄ0U\u0011æsx½\t\u0090\u009aÉ+Î¼4M\u0015Þ\u0014p½\u0001\u0085\u0092ü#Â´'EJÖ_h»ù\u0099\u008aï\u001bÈ¬4=kÎN`¸ñ\u0084\u0082ûø\u009c\u0096Z%v´\tCçÒÇa¨ÿ|\u008eD\u001ds¬\u0002;òÊÃY\u009d÷p\u0086\u0015\u00158¤\f3æÂÈQ\u0097ïk~L\r1\u009c\u000f+ãº¤ê±\u0084w7[¦$QÊÀês\u0085íQ\u009ci\u000f/¾))ÆØìK±å\u0017\u0094t\u0007\u0006¶!!ÉÐæCñýRlx\u001f\u0000\u008e,9Å¨\u008f[ªõEde\u0017\u0007\u00862\u007f\r\u007f\t\u0011Þ@4\u007f\fÊ\r¤\u009d\u0017ñ\u0086Åqaà\u0014SeÍ²¼\u008f/Î\u009eÜ\t\"ø\u0016kX\u00adðÃ`p\fá8\u0016\u009c\u0087ë4\u0092ªAÛlH\tù%n\u0099\u009fù\f¡¢VÓo@\rñ5f×\u0097ú\u0004\u009cºO+hX\u001cÉ.~Ø\u0084Ìê\\Y0È\u0004? ®×\u001d®\u0083}òPa5Ð\u0019G¥¶À%\u0099\u008bwúOi7\u0092ØüHO$Þ\u0010)´¸Ã\u000bº\u0095iäDw!Æ\rQ± Â3\u008d\u009d`ìW\u007f#\u007f\n\u0011\u008d¢ê3ÇÄfU\u0013æbxµ\t\u0088\u009aÉ+ß¼>M\u0000ÞYpº\u007f\n\u0011\u008d¢ê3ÇÄ=U\u0007æjx÷\t\u0091\u009aÿ+É¼cM\rÞSp½\u0001\u0093\u0092Ê#Ã´\"E\bÖUh½ù\u0094\u008a×\u001bÉ¬#=yÎI`¶ñµ\u0082þ\u0013Å¤(5kÆ\u001dX§é\u0086\u007f\n\u0011\u009a¢ö3ÂÄfU\u0000ætx¬\t¢\u009añ+Û¼?\u0013'}·ÎÛ_ï¨K9-\u008aY\u0014\u0081e\u008föÏGïÐ\f!)\u007f\n\u0011\u009a¢ö3ÂÄfU\u0011æhx»\t\u0096\u009aó+ß¼cM\u0003ÞIp«\u0001\u0096\u0092ú#Â´'E\u0001ÖKh¶\u0096\\øÛK¼Ú\u0091-k¼Q\u000f<\u0091¡àÇs©Â\u009fU5¤[7\u0005\u0099ëèÄ{°Ê\u008c]s¬]?\u0003\u0081à\u0010Äc¬ò¤EzÔ#'\u0003\u0089©\u0018Ïk¶\u0084\u0004ê\u0094YøÈÌ?h®\u000e\u001dz\u0083¢ò\u0092aûÐÆG'\u009bJõÚF¶×\u0082 &±@\u00024\u009cìíÚ~¯Ï\u0099Xc¨,Æ¼uÐää\u0013@\u0082&1R¯\u008aÞ¶MÕüêk\u0004f \b0»\\*hÝÌLªÿÞa\u0006\u00108\u0083N2h¥\u0083\u0002ÆlVß:N\u000e¹ª(Ì\u009b¸\u0005`tGç7V\u0014Áçøt\u0096ä%\u0088´¼C\u0018Ò~a\nÿÒ\u008eó\u001d\u008f¬´;[ÊoY'\u007f\n\u0011\u009a¢ö3ÂÄfU\u0000ætx¬\t¢\u009aÿ+Æ¼)\u0089\u0012ç\u0082TêÅØ20£U\u0010{\u008e¯ÿ\u0092làÝßJ;»\u0018(F\u0086´÷Çd£ÕÎB9³S C\u009e¹\u000f\u009b|ûÔ\u0080º\u0019\tw\u0098Joìþ\u009fMäÓ<¢\u00131s\u0080V\u0017µæÄuòÛ&ª\u000e9L\u0088L\u001f¨î\u009c}ÖÃ<R;!m°K\u0007¨\u0096ôeÄ\u007f\n\u0011\u008e¢á3ÛÄ*UMænx·\t\u008d\u009aù+Ù¼8M\u0012\u007f\u0015\u0011\u0098¢õ3\u0094Äss\u0003\u001d\u0087®è?ÒÈ#YDê}t´\u0005\u0098\u0096ù'\u008d°(A\tÒC|¥\u007fB\u0011\u008c¢ò3ØÄ%U\rædxö\t\u009a\u009aù+Ç¼(M\u0007ÞSp¬\u0001\u0098\u0092»#Ý´,\u007fI\u0011\u0097¢ñ3óÄ\u0005U'æTx\u0087\t\u009f\u009aå+ß¼bM\u0012ÞU\u007f\n\u0011\u009b¢ç3×ÄfU\u000fæbx¼\t\u0094\u009a÷+ô¼/M\u000eÞ^pº\u0001\u0093\u0092æ#\u0080´;E\tÖU\u007fG\u0011\u0092¢æ3ÑÄ:U\u0016æfx»\t\u0096\u009aåS*=»\u008eÇ\u001f÷èFy/ÊHT\u008d%³¶Â\u0007øQÛ?K\u008c#\u001d\u0011êù{\u009cÈ²Vf'[´)\u0005\u0016\u0092òcÑð\u008f^}/\u000e¼j\r\u001b\u009aâk\u009aø\u0089Fs×V¤*5R\u0082ï\u0013§à\u0081\u007f\n\u0011\u008e¢á3ÛÄ*UMædx¨\t\u0088\u009aÿ+Å¼*M\u000e\u007fb\u0011\u0091¢ÿ3ÐÄ/U\u000bætx°º&Ô¶gÞöì\u0001\u0004\u0090a#F½\u009dÌ¢_Ùî¨y\u0010\u0088?\u001byµ\u0095ÄµWÕæçq\u001c\u0080g\u0013v\u00ad\u008b<©O\u008bÞ±iEøT\u000b\u007f¥\u00904èGÎÖåa\nð@\u0003p\u009d\u008e,¬¿ÜÎÿYzè\\{\u007f\u0095\u008a$µ·ÄÆ\u001bQ6".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
            f28108a = cArr;
            f28109b = -4952711666355072514L;
        }

        public setPivotYN16904(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:4:0x0026). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String a(byte r5, int r6, int r7) {
            /*
                int r5 = r5 * 2
                int r5 = 4 - r5
                int r7 = r7 * 3
                int r0 = 1 - r7
                int r6 = 106 - r6
                byte[] r0 = new byte[r0]
                r1 = 0
                int r7 = 0 - r7
                byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28113f
                if (r2 != 0) goto L16
                r3 = r7
                r4 = r1
                goto L26
            L16:
                r3 = r1
            L17:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r1)
                return r5
            L24:
                r3 = r2[r5]
            L26:
                int r3 = -r3
                int r6 = r6 + r3
                int r5 = r5 + 1
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.a(byte, int, int):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x018d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void b(char r35, int r36, int r37, java.lang.Object[] r38) {
            /*
                Method dump skipped, instructions count: 408
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.b(char, int, int, java.lang.Object[]):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:4:0x002d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void c(byte r7, byte r8, short r9, java.lang.Object[] r10) {
            /*
                int r9 = r9 * 3
                int r9 = 4 - r9
                int r8 = r8 * 4
                int r8 = 3 - r8
                int r7 = 99 - r7
                byte[] r0 = new byte[r9]
                r1 = 0
                byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28112e
                if (r2 != 0) goto L15
                r4 = r1
                r3 = r2
                r2 = r8
                goto L2d
            L15:
                r3 = r1
            L16:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r0[r3] = r5
                if (r4 != r9) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r0, r1)
                r10[r1] = r7
                return
            L25:
                int r8 = r8 + 1
                r3 = r2[r8]
                r6 = r2
                r2 = r8
                r8 = r3
                r3 = r6
            L2d:
                int r7 = r7 + r8
                int r7 = r7 + 6
                r8 = r2
                r2 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.c(byte, byte, short, java.lang.Object[]):void");
        }

        public static void d() {
            f28112e = new byte[]{123, -74, 73, -20, 6, -5, 3};
        }

        public static void e() {
            f28113f = new byte[]{42, -37, -68, -127};
        }

        /* JADX WARN: Can't wrap try/catch for region: R(36:152|(1:154)|155|156|(2:158|(1:160)(1:356))(1:357)|161|162|(1:164)|165|(5:167|(1:169)|170|171|(20:173|174|175|(1:177)|178|(1:180)(5:298|299|(1:301)|302|303)|181|(3:185|(2:186|(2:188|(6:190|191|(1:193)(1:212)|194|195|(1:211)(4:197|198|(5:200|(1:202)|203|204|(1:206)(1:208))(1:210)|209))(6:213|214|(1:216)|217|218|(1:221)(4:220|198|(0)(0)|209)))(2:222|223))|207)|224|(2:225|(4:227|(6:229|(2:231|(2:233|(11:239|240|241|242|243|244|245|246|(2:248|249)(1:283)|250|(2:252|253)(2:282|238)))(3:290|291|292))(1:293)|235|236|237|238)|294|295)(2:296|297))|254|255|256|(5:260|261|(1:263)(1:278)|264|(6:266|267|268|(1:270)|271|272))|280|267|268|(0)|271|272))(1:355)|304|305|(3:308|(5:310|311|(1:313)(1:341)|314|315)(5:342|343|(1:345)|346|347)|306)|349|350|(1:352)(1:354)|353|174|175|(0)|178|(0)(0)|181|(4:183|185|(3:186|(0)(0)|209)|207)|224|(3:225|(0)(0)|295)|254|255|256|(6:258|260|261|(0)(0)|264|(0))|280|267|268|(0)|271|272) */
        /* JADX WARN: Code restructure failed: missing block: B:281:0x399c, code lost:
        
            r4 = (~(r65 & 151)) & (r65 | 151);
         */
        /* JADX WARN: Code restructure failed: missing block: B:316:0x2961, code lost:
        
            if (r6 != null) goto L274;
         */
        /* JADX WARN: Code restructure failed: missing block: B:317:0x2b47, code lost:
        
            r8 = r26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:319:0x2b49, code lost:
        
            r6 = r25 + 1;
            r3 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28110c;
            com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28111d = ((r3 & 111) + (r3 | 111)) % 128;
            r3 = r24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:321:0x29d4, code lost:
        
            if (r6.isEmpty() != false) goto L295;
         */
        /* JADX WARN: Code restructure failed: missing block: B:322:0x29d6, code lost:
        
            r8 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28110c;
            r10 = (r8 & 93) + (r8 | 93);
            com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.f28111d = r10 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:323:0x29e3, code lost:
        
            if ((r10 % 2) != 0) goto L282;
         */
        /* JADX WARN: Code restructure failed: missing block: B:324:0x29e5, code lost:
        
            r12 = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:325:0x29e7, code lost:
        
            if (r9.length == 1) goto L281;
         */
        /* JADX WARN: Code restructure failed: missing block: B:326:0x29ea, code lost:
        
            r14 = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:327:0x2adc, code lost:
        
            r3 = r25 + 10;
            r8 = ((~r3) & r65) | (r3 & r15);
            r3 = ((r7 ^ 102) + ((r7 & 102) << 1)) - 101;
         */
        /* JADX WARN: Code restructure failed: missing block: B:328:0x2aeb, code lost:
        
            if (r3 <= 1) goto L293;
         */
        /* JADX WARN: Code restructure failed: missing block: B:329:0x2aed, code lost:
        
            r12 = 0;
            r11 = new java.lang.Object[1];
            b((char) (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), 1606 - (~(-(android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)))), 0 - (~(android.os.SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1))), r11);
            r5.append((java.lang.String) r11[0]);
         */
        /* JADX WARN: Code restructure failed: missing block: B:330:0x2b19, code lost:
        
            r5.append(r14[r12]);
            r7 = (char) (16170 - (~android.view.View.getDefaultSize(r12, r12)));
            r9 = android.view.View.resolveSize(r12, r12) + 1608;
            r10 = android.view.Gravity.getAbsoluteGravity(r12, r12);
            r11 = (r10 ^ 1) + ((r10 & 1) << 1);
            r10 = new java.lang.Object[1];
            b(r7, r9, r11, r10);
            r5.append((java.lang.String) r10[r12]);
            r5.append(r6);
            r7 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:332:0x2b18, code lost:
        
            r12 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:333:0x29f1, code lost:
        
            r10 = new java.lang.Object[2];
            r10[r12] = r3;
            r10[0] = r6;
            r8 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(-1363379003);
         */
        /* JADX WARN: Code restructure failed: missing block: B:334:0x29ff, code lost:
        
            if (r8 != null) goto L287;
         */
        /* JADX WARN: Code restructure failed: missing block: B:335:0x2a01, code lost:
        
            r40 = (android.media.AudioTrack.getMinVolume() > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.media.AudioTrack.getMinVolume() == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 52;
            r8 = 1415 - android.view.KeyEvent.getDeadChar(0, 0);
            r11 = (char) ((android.view.KeyEvent.getMaxKeyCode() >> 16) + 3047);
            r12 = (byte) 0;
            r13 = r12;
            r8 = new java.lang.Object[1];
            c(r12, r13, r13, r8);
            r8 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r40, r8, r11, 1896341008, false, (java.lang.String) r8[0], new java.lang.Class[]{r4, java.lang.String[].class});
         */
        /* JADX WARN: Code restructure failed: missing block: B:336:0x2a3e, code lost:
        
            r10 = ((java.lang.Long) ((java.lang.reflect.Method) r8).invoke(null, r10)).longValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:337:0x2a4b, code lost:
        
            r12 = 325386600;
            r14 = r9;
            r8 = ((-489) * r10) + (491 * r12);
            r34 = r12 ^ r3;
            r10 = r10 ^ r3;
            r8 = (int) java.lang.Runtime.getRuntime().totalMemory();
            r36 = (((r34 | r10) | (r8 ^ r3)) * (-490)) + r8;
            r8 = 490;
            r8 = ((r8 * r34) + (((((r10 | r8) ^ r3) | ((r12 | r10) ^ r3)) * r8) + r36)) + 464741023;
            r10 = (int) java.lang.Runtime.getRuntime().freeMemory();
         */
        /* JADX WARN: Code restructure failed: missing block: B:338:0x2ada, code lost:
        
            if (((((int) (r8 >> 32)) & ((((~(r10 | (-839489680))) | (-866762144)) * 433) + ((((~((-597736732) | r10)) | (-839489680)) * (-433)) + (((~((~r10) | (-269025413))) * 433) - 162584970)))) | (((int) r8) & ((((~(1728956744 | r15)) | (-608839750)) * 494) + ((((-4333574) | r15) * 494) - 1318100137)))) == 0) goto L295;
         */
        /* JADX WARN: Code restructure failed: missing block: B:339:0x29ed, code lost:
        
            r12 = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:340:0x29ef, code lost:
        
            if (r9.length == 1) goto L281;
         */
        /* JADX WARN: Code restructure failed: missing block: B:348:0x29ce, code lost:
        
            if (r6 != null) goto L274;
         */
        /* JADX WARN: Removed duplicated region for block: B:108:0x1222 A[Catch: all -> 0x3bb7, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x12e4  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x13e9  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x162b  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x18aa A[Catch: all -> 0x3bb7, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:152:0x199c A[Catch: all -> 0x3bb7, TRY_ENTER, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:177:0x2bf6 A[Catch: all -> 0x3bb7, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:180:0x2c3f  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x31d2  */
        /* JADX WARN: Removed duplicated region for block: B:200:0x3465 A[Catch: all -> 0x3bb7, TRY_ENTER, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:210:0x3550 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:222:0x3563 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:227:0x37d2  */
        /* JADX WARN: Removed duplicated region for block: B:263:0x397d A[Catch: IOException -> 0x399a, Exception -> 0x399c, TryCatch #0 {IOException -> 0x399a, blocks: (B:261:0x3940, B:263:0x397d, B:264:0x3983), top: B:260:0x3940 }] */
        /* JADX WARN: Removed duplicated region for block: B:266:0x398c  */
        /* JADX WARN: Removed duplicated region for block: B:270:0x39ee A[Catch: all -> 0x3bb7, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:278:0x3982  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x38c3 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:298:0x2c53  */
        /* JADX WARN: Removed duplicated region for block: B:358:0x3ae4  */
        /* JADX WARN: Removed duplicated region for block: B:376:0x15cb  */
        /* JADX WARN: Removed duplicated region for block: B:378:0x12fe  */
        /* JADX WARN: Removed duplicated region for block: B:399:0x11a7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:401:0x100c  */
        /* JADX WARN: Removed duplicated region for block: B:405:0x0f1a  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0f04  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0f24  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0f82 A[Catch: all -> 0x3bb7, TryCatch #5 {all -> 0x3bb7, blocks: (B:6:0x00f3, B:8:0x00fd, B:9:0x014e, B:21:0x032e, B:23:0x0338, B:24:0x037b, B:30:0x0582, B:32:0x058f, B:33:0x05c7, B:38:0x07ae, B:40:0x07b4, B:41:0x07f1, B:43:0x0915, B:45:0x0924, B:46:0x095e, B:53:0x0ae7, B:55:0x0af1, B:56:0x0b39, B:62:0x0dc1, B:64:0x0dce, B:65:0x0e09, B:84:0x0f75, B:86:0x0f82, B:87:0x0fc1, B:94:0x1124, B:96:0x1131, B:97:0x1176, B:106:0x1213, B:108:0x1222, B:109:0x125a, B:121:0x147d, B:123:0x1487, B:124:0x14d3, B:137:0x163f, B:139:0x164c, B:140:0x168c, B:146:0x18a4, B:148:0x18aa, B:149:0x18e4, B:152:0x199c, B:154:0x19ad, B:155:0x19ec, B:162:0x1b3f, B:164:0x1b4c, B:165:0x1b88, B:167:0x1b91, B:169:0x1baa, B:170:0x1be2, B:175:0x2be9, B:177:0x2bf6, B:178:0x2c36, B:191:0x31e2, B:193:0x31ec, B:194:0x3237, B:200:0x3465, B:202:0x346f, B:203:0x34ad, B:214:0x32ee, B:216:0x32f8, B:217:0x333b, B:268:0x39e4, B:270:0x39ee, B:271:0x3a2f, B:299:0x2c56, B:301:0x2c6c, B:302:0x2ca3, B:311:0x28f4, B:313:0x2901, B:314:0x2950, B:333:0x29f1, B:335:0x2a01, B:336:0x2a3e, B:343:0x296f, B:345:0x297c, B:346:0x29bc, B:363:0x1758, B:365:0x1765, B:366:0x17a1, B:413:0x0c03, B:415:0x0c0d, B:416:0x0c50, B:425:0x06a9, B:427:0x06b6, B:428:0x06f3, B:434:0x0735, B:436:0x0742, B:437:0x0786, B:445:0x043d, B:447:0x0447, B:448:0x048a), top: B:5:0x00f3 }] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x1009  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x1122  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object[] vD14832N6715(android.content.Context r64, int r65, int r66, int r67) {
            /*
                Method dump skipped, instructions count: 15296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.setPivotYN16904.vD14832N6715(android.content.Context, int, int, int):java.lang.Object[]");
        }
    }

    public getAutofillType(Context context, LocationManager locationManager, Geocoder geocoder) {
        this.f28105a = context;
        this.f28106b = locationManager;
        this.f28107c = geocoder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00f9, code lost:
    
        if (r9 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0114, code lost:
    
        r9 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.f28103f;
        com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.f28104g = ((r9 ^ 115) + ((r9 & 115) << 1)) % 128;
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0104, code lost:
    
        r10 = com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.f28103f;
        com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.f28104g = ((r10 & 119) + (r10 | 119)) % 128;
        r9 = r9.getCountryCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0102, code lost:
    
        if (r9 != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object d(java.lang.Object[] r18, int r19, int r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.getAutofillType.d(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public final Location a(long j10) {
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this.f28105a);
        Intrinsics.checkNotNull(fusedLocationProviderClient);
        AbstractC1046a.W(100);
        Preconditions.checkArgument(j10 > 0, "durationMillis must be greater than 0");
        C1926c2 c1926c2 = new C1926c2(fusedLocationProviderClient, new CurrentLocationRequest(10000L, 0, 100, j10, false, 0, new WorkSource(null), null));
        C1930d1 c1930d1 = new C1930d1();
        c1926c2.invoke(c1930d1);
        Location location = (Location) c1930d1.b();
        int i10 = f28104g;
        f28103f = ((i10 & 53) + (i10 | 53)) % 128;
        return location;
    }

    public final Location b(String str) {
        int i10 = f28103f;
        f28104g = ((i10 ^ 101) + ((i10 & 101) << 1)) % 128;
        LocationManager locationManager = this.f28106b;
        Intrinsics.checkNotNull(locationManager);
        if (locationManager.isLocationEnabled()) {
            C1936e2 c1936e2 = new C1936e2(this, str);
            C1930d1 c1930d1 = new C1930d1();
            c1936e2.invoke(c1930d1);
            Location location = (Location) c1930d1.b();
            f28104g = (f28103f + 45) % 128;
            return location;
        }
        int i11 = f28104g;
        int i12 = (i11 & 63) + (i11 | 63);
        f28103f = i12 % 128;
        if (i12 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final ArrayList c() {
        f28104g = (f28103f + 47) % 128;
        LocationManager locationManager = this.f28106b;
        Intrinsics.checkNotNull(locationManager);
        List<String> allProviders = locationManager.getAllProviders();
        Intrinsics.checkNotNull(allProviders);
        ArrayList H4 = CollectionsKt.H(allProviders);
        int i10 = f28104g + 37;
        f28103f = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 38 / 0;
        }
        return H4;
    }
}
