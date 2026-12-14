package Sh;

import android.util.Log;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public final class u implements o {

    /* renamed from: b, reason: collision with root package name */
    public static final u f15103b = new u(t.INSTANCE);

    /* renamed from: a, reason: collision with root package name */
    public final t f15104a;

    public u(t tVar) {
        this.f15104a = tVar;
    }

    @Override // Sh.o
    public final MethodCall a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        t tVar = this.f15104a;
        Object readValue = tVar.readValue(byteBuffer);
        Object readValue2 = tVar.readValue(byteBuffer);
        if (!(readValue instanceof String) || byteBuffer.hasRemaining()) {
            throw new IllegalArgumentException("Method call corrupted");
        }
        return new MethodCall(readValue2, (String) readValue);
    }

    @Override // Sh.o
    public final ByteBuffer b(Object obj) {
        s sVar = new s();
        sVar.write(0);
        this.f15104a.writeValue(sVar, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(sVar.size());
        allocateDirect.put(sVar.a(), 0, sVar.size());
        return allocateDirect;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0 == 1) goto L10;
     */
    @Override // Sh.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.nio.ByteBuffer r5) {
        /*
            r4 = this;
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            r5.order(r0)
            byte r0 = r5.get()
            Sh.t r1 = r4.f15104a
            if (r0 == 0) goto L13
            r2 = 1
            if (r0 != r2) goto L44
            goto L1e
        L13:
            java.lang.Object r0 = r1.readValue(r5)
            boolean r2 = r5.hasRemaining()
            if (r2 != 0) goto L1e
            return r0
        L1e:
            java.lang.Object r0 = r1.readValue(r5)
            java.lang.Object r2 = r1.readValue(r5)
            java.lang.Object r1 = r1.readValue(r5)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L44
            if (r2 == 0) goto L34
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L44
        L34:
            boolean r5 = r5.hasRemaining()
            if (r5 != 0) goto L44
            Sh.k r5 = new Sh.k
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = (java.lang.String) r2
            r5.<init>(r0, r2, r1)
            throw r5
        L44:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Envelope corrupted"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Sh.u.c(java.nio.ByteBuffer):java.lang.Object");
    }

    @Override // Sh.o
    public final ByteBuffer d(MethodCall methodCall) {
        s sVar = new s();
        String str = methodCall.f47337a;
        t tVar = this.f15104a;
        tVar.writeValue(sVar, str);
        tVar.writeValue(sVar, methodCall.f47338b);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(sVar.size());
        allocateDirect.put(sVar.a(), 0, sVar.size());
        return allocateDirect;
    }

    @Override // Sh.o
    public final ByteBuffer e(String str, String str2) {
        s sVar = new s();
        sVar.write(1);
        t tVar = this.f15104a;
        tVar.writeValue(sVar, UiComponentContainer.RESULT_ERROR);
        tVar.writeValue(sVar, str);
        tVar.writeValue(sVar, null);
        tVar.writeValue(sVar, str2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(sVar.size());
        allocateDirect.put(sVar.a(), 0, sVar.size());
        return allocateDirect;
    }

    @Override // Sh.o
    public final ByteBuffer f(String str, String str2, Object obj) {
        s sVar = new s();
        sVar.write(1);
        t tVar = this.f15104a;
        tVar.writeValue(sVar, str);
        tVar.writeValue(sVar, str2);
        if (obj instanceof Throwable) {
            tVar.writeValue(sVar, Log.getStackTraceString((Throwable) obj));
        } else {
            tVar.writeValue(sVar, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(sVar.size());
        allocateDirect.put(sVar.a(), 0, sVar.size());
        return allocateDirect;
    }
}
