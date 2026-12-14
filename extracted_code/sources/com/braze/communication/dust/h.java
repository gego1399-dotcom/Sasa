package com.braze.communication.dust;

import Rh.C;
import com.braze.managers.d0;
import com.braze.managers.e0;
import com.braze.managers.f0;
import dl.G;
import java.net.HttpURLConnection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public Ref.ObjectRef f24339a;

    /* renamed from: b, reason: collision with root package name */
    public Ref.ObjectRef f24340b;

    /* renamed from: c, reason: collision with root package name */
    public int f24341c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f24343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f24344f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f24345g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f24346h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f24347i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f0 f0Var, e0 e0Var, i iVar, d0 d0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f24343e = f0Var;
        this.f24344f = e0Var;
        this.f24345g = iVar;
        this.f24346h = d0Var;
        this.f24347i = str;
    }

    public static final String a(String str) {
        return C.p("Starting DUST stream to ", str);
    }

    public static final String b(Ref.ObjectRef objectRef) {
        return j0.f.f(((HttpURLConnection) objectRef.f50892a).getResponseCode(), "DUST stream connection failed with response code ");
    }

    public static final String c() {
        return "Stream connection job cancelled";
    }

    public static final String d() {
        return "Closing stream connection data";
    }

    public static final String e() {
        return "Stream job finished";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f24343e, this.f24344f, this.f24345g, this.f24346h, this.f24347i, continuation);
        hVar.f24342d = obj;
        return hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0145, code lost:
    
        if (r0 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0196, code lost:
    
        com.braze.support.BrazeLogger.brazelog$default(com.braze.support.BrazeLogger.INSTANCE, com.braze.communication.dust.i.f24348b, (com.braze.support.BrazeLogger.Priority) null, (java.lang.Throwable) null, false, (kotlin.jvm.functions.Function0) new E5.c(3), 14, (java.lang.Object) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x01ab, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0193, code lost:
    
        r0.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0191, code lost:
    
        if (r0 != null) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0151 A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:7:0x0019, B:8:0x00f2, B:34:0x014b, B:36:0x0151, B:37:0x0176, B:41:0x0164, B:51:0x0065), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0164 A[Catch: all -> 0x0108, TryCatch #3 {all -> 0x0108, blocks: (B:7:0x0019, B:8:0x00f2, B:34:0x014b, B:36:0x0151, B:37:0x0176, B:41:0x0164, B:51:0x0065), top: B:2:0x000c }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return j0.f.f(((HttpURLConnection) objectRef.f50892a).getResponseCode(), "DUST stream response code ");
    }

    public static final String b() {
        return "Caught unexpected exception listening to DUST stream";
    }

    public static final String a() {
        return "Stream job coroutine no longer active";
    }
}
