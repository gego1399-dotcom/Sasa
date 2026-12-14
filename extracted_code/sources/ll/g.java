package Ll;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import androidx.appcompat.widget.C1243n0;
import hd.B;
import hd.L;
import hd.q0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import nh.h;
import ul.k;
import yl.t;

/* loaded from: classes.dex */
public final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9908a;

    /* renamed from: b, reason: collision with root package name */
    public int f9909b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9910c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9911d;

    public /* synthetic */ g() {
        this.f9908a = 4;
    }

    @Override // nh.h
    public void b(nh.f fVar) {
        ((Handler) this.f9911d).post(fVar.f53058b);
    }

    @Override // nh.h
    public void c() {
        HandlerThread handlerThread = (HandlerThread) this.f9910c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f9910c = null;
            this.f9911d = null;
        }
    }

    public q0 d(boolean z5) {
        L l10;
        L l11;
        if (z5 && (l11 = (L) this.f9911d) != null) {
            throw l11.a();
        }
        q0 f6 = q0.f(this.f9909b, (Object[]) this.f9910c, this);
        if (!z5 || (l10 = (L) this.f9911d) == null) {
            return f6;
        }
        throw l10.a();
    }

    public Object e(int i10) {
        SparseArray sparseArray = (SparseArray) this.f9910c;
        if (this.f9909b == -1) {
            this.f9909b = 0;
        }
        while (true) {
            int i11 = this.f9909b;
            if (i11 <= 0 || i10 >= sparseArray.keyAt(i11)) {
                break;
            }
            this.f9909b--;
        }
        while (this.f9909b < sparseArray.size() - 1 && i10 >= sparseArray.keyAt(this.f9909b + 1)) {
            this.f9909b++;
        }
        return sparseArray.valueAt(this.f9909b);
    }

    public String f() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f9909b + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = ((Object[]) this.f9910c)[i11];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!Intrinsics.areEqual(serialDescriptor.l(), k.f56474l)) {
                    int i12 = ((int[]) this.f9911d)[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(serialDescriptor.e(i12));
                    }
                } else if (((int[]) this.f9911d)[i11] != -1) {
                    sb2.append("[");
                    sb2.append(((int[]) this.f9911d)[i11]);
                    sb2.append("]");
                }
            } else if (obj != t.f58632a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    public void g(Object obj, Object obj2) {
        int i10 = (this.f9909b + 1) * 2;
        Object[] objArr = (Object[]) this.f9910c;
        if (i10 > objArr.length) {
            this.f9910c = Arrays.copyOf(objArr, B.f(objArr.length, i10));
        }
        Vb.c.g(obj, obj2);
        Object[] objArr2 = (Object[]) this.f9910c;
        int i11 = this.f9909b;
        int i12 = i11 * 2;
        objArr2[i12] = obj;
        objArr2[i12 + 1] = obj2;
        this.f9909b = i11 + 1;
    }

    public void h(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.f9909b) * 2;
            Object[] objArr = (Object[]) this.f9910c;
            if (size > objArr.length) {
                this.f9910c = Arrays.copyOf(objArr, B.f(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g(entry.getKey(), entry.getValue());
        }
    }

    @Override // nh.h
    public void start() {
        HandlerThread handlerThread = new HandlerThread("Sqflite", this.f9909b);
        this.f9910c = handlerThread;
        handlerThread.start();
        this.f9911d = new Handler(((HandlerThread) this.f9910c).getLooper());
    }

    public String toString() {
        switch (this.f9908a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                if (((Gl.B) this.f9910c) == Gl.B.HTTP_1_0) {
                    sb2.append("HTTP/1.0");
                } else {
                    sb2.append("HTTP/1.1");
                }
                sb2.append(' ');
                sb2.append(this.f9909b);
                sb2.append(' ');
                sb2.append((String) this.f9911d);
                String sb3 = sb2.toString();
                Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
                return sb3;
            case 4:
                return f();
            default:
                return super.toString();
        }
    }

    public g(Gl.B b7, int i10, String str) {
        this.f9908a = 0;
        this.f9910c = b7;
        this.f9909b = i10;
        this.f9911d = str;
    }

    public g(C1243n0 c1243n0) {
        this.f9908a = 1;
        this.f9910c = new SparseArray();
        this.f9911d = c1243n0;
        this.f9909b = -1;
    }

    public g(int i10, int i11) {
        this.f9908a = i11;
        switch (i11) {
            case 3:
                this.f9909b = i10;
                break;
            default:
                this.f9910c = new Object[i10 * 2];
                this.f9909b = 0;
                break;
        }
    }
}
