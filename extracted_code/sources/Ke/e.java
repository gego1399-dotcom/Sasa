package Ke;

import dl.G;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f9149j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ f f9150k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f9151l;
    public final /* synthetic */ G4.b m;
    public final /* synthetic */ c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Map map, G4.b bVar, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f9150k = fVar;
        this.f9151l = map;
        this.m = bVar;
        this.n = cVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f9150k, this.f9151l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
    
        if (r2.invoke(r9, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        if (r2.invoke(r1, r8) != r0) goto L37;
     */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f9149j
            Ke.c r2 = r8.n
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L28
            if (r1 == r5) goto L20
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.a(r9)
            goto Le1
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L25
            goto Le1
        L25:
            r9 = move-exception
            goto Lce
        L28:
            kotlin.ResultKt.a(r9)
            Ke.f r9 = r8.f9150k     // Catch: java.lang.Exception -> L25
            java.net.URL r9 = Ke.f.a(r9)     // Catch: java.lang.Exception -> L25
            java.net.URLConnection r9 = r9.openConnection()     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection"
            kotlin.jvm.internal.Intrinsics.b(r9, r1)     // Catch: java.lang.Exception -> L25
            javax.net.ssl.HttpsURLConnection r9 = (javax.net.ssl.HttpsURLConnection) r9     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = "GET"
            r9.setRequestMethod(r1)     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = "Accept"
            java.lang.String r6 = "application/json"
            r9.setRequestProperty(r1, r6)     // Catch: java.lang.Exception -> L25
            java.lang.Object r1 = r8.f9151l     // Catch: java.lang.Exception -> L25
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> L25
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L25
        L52:
            boolean r6 = r1.hasNext()     // Catch: java.lang.Exception -> L25
            if (r6 == 0) goto L6e
            java.lang.Object r6 = r1.next()     // Catch: java.lang.Exception -> L25
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Exception -> L25
            java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Exception -> L25
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L25
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L25
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L25
            r9.setRequestProperty(r7, r6)     // Catch: java.lang.Exception -> L25
            goto L52
        L6e:
            int r1 = r9.getResponseCode()     // Catch: java.lang.Exception -> L25
            r6 = 200(0xc8, float:2.8E-43)
            if (r1 != r6) goto Lb4
            java.io.InputStream r9 = r9.getInputStream()     // Catch: java.lang.Exception -> L25
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L25
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L25
            r4.<init>(r9)     // Catch: java.lang.Exception -> L25
            r1.<init>(r4)     // Catch: java.lang.Exception -> L25
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L25
            r4.<init>()     // Catch: java.lang.Exception -> L25
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Exception -> L25
            r6.<init>()     // Catch: java.lang.Exception -> L25
        L8e:
            java.lang.String r7 = r1.readLine()     // Catch: java.lang.Exception -> L25
            r6.f50892a = r7     // Catch: java.lang.Exception -> L25
            if (r7 == 0) goto L9a
            r4.append(r7)     // Catch: java.lang.Exception -> L25
            goto L8e
        L9a:
            r1.close()     // Catch: java.lang.Exception -> L25
            r9.close()     // Catch: java.lang.Exception -> L25
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L25
            r9.<init>(r1)     // Catch: java.lang.Exception -> L25
            G4.b r1 = r8.m     // Catch: java.lang.Exception -> L25
            r8.f9149j = r5     // Catch: java.lang.Exception -> L25
            java.lang.Object r9 = r1.invoke(r9, r8)     // Catch: java.lang.Exception -> L25
            if (r9 != r0) goto Le1
            goto Le0
        Lb4:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L25
            r9.<init>()     // Catch: java.lang.Exception -> L25
            java.lang.String r5 = "Bad response code: "
            r9.append(r5)     // Catch: java.lang.Exception -> L25
            r9.append(r1)     // Catch: java.lang.Exception -> L25
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Exception -> L25
            r8.f9149j = r4     // Catch: java.lang.Exception -> L25
            java.lang.Object r9 = r2.invoke(r9, r8)     // Catch: java.lang.Exception -> L25
            if (r9 != r0) goto Le1
            goto Le0
        Lce:
            java.lang.String r1 = r9.getMessage()
            if (r1 != 0) goto Ld8
            java.lang.String r1 = r9.toString()
        Ld8:
            r8.f9149j = r3
            java.lang.Object r9 = r2.invoke(r1, r8)
            if (r9 != r0) goto Le1
        Le0:
            return r0
        Le1:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Ke.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
