package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\t2 \u0010\b\u001a\u001c\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0002*\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005H\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ThreadsInfoSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/threads_info/ThreadsInfo;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/threads_info/ThreadsInfoResult;", "threadsInfoResult", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "withReducedInfoSize$fpjs_pro_release", "(Ljava/util/List;)Lcom/cloned/github/michaelbull/result/Result;", "withReducedInfoSize", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.u2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2008u2 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2008u2 f28457a = new C2008u2();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28458b = P28427.T6.f27493e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f28459c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28460d = 1;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x013f, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001b, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d = ((r1 ^ 97) + ((r1 & 97) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002b, code lost:
    
        r10 = (java.util.List) ((com.fingerprintjs.android.fpjs_pro_internal.component8) r10).component9;
        r1 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r10, 10);
        r0 = new java.util.ArrayList(r1);
        r10 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003a, code lost:
    
        r1 = com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d;
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28459c = ((r1 & 99) + (r1 | 99)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        if (r10.hasNext() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004b, code lost:
    
        r1 = kotlin.text.StringsKt__StringsKt.lines(new kotlin.text.Regex(com.fingerprintjs.android.fpjs_pro_internal.P28427.U1.f27496e.vD14832N6715()).d((java.lang.String) r10.next(), com.fingerprintjs.android.fpjs_pro_internal.P28427.Y1.f27528e.vD14832N6715()));
        r4 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d = (com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28459c + 37) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (r1.hasNext() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        r5 = com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d;
        r6 = (r5 ^ 125) + ((r5 & 125) << 1);
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28459c = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
    
        if ((r6 % 2) != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        r5 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (kotlin.text.StringsKt.G1((java.lang.String) r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        r4.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:
    
        kotlin.text.StringsKt.G1((java.lang.String) r1.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b0, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        r0.add(kotlin.collections.CollectionsKt.T(r4, com.fingerprintjs.android.fpjs_pro_internal.P28427.C1854s2.f27687e.vD14832N6715(), null, null, null, 62));
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if ((r10 instanceof com.fingerprintjs.android.fpjs_pro_internal.component8) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        r0 = new com.fingerprintjs.android.fpjs_pro_internal.component8(kotlin.collections.CollectionsKt.G0(kotlin.collections.CollectionsKt.J0(r0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d1, code lost:
    
        r10 = com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d;
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28459c = ((r10 & 93) + (r10 | 93)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00de, code lost:
    
        r0 = new com.fingerprintjs.android.fpjs_pro_internal.setTopP6481(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0019, code lost:
    
        if ((r10 instanceof com.fingerprintjs.android.fpjs_pro_internal.component8) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00f5, code lost:
    
        if ((r10 instanceof com.fingerprintjs.android.fpjs_pro_internal.setTopP6481) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x00f7, code lost:
    
        r1 = r1 + 53;
        com.fingerprintjs.android.fpjs_pro_internal.C2008u2.f28460d = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00ff, code lost:
    
        if ((r1 % 2) != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0101, code lost:
    
        r3 = 1 / 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fingerprintjs.android.fpjs_pro_internal.gF31878 a(com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 r10) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C2008u2.a(com.fingerprintjs.android.fpjs_pro_internal.N14263A23323):com.fingerprintjs.android.fpjs_pro_internal.gF31878");
    }
}
