package A2;

import C2.I;
import C2.K;
import I2.C;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import k3.F;
import k3.y;
import nc.Z;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class d implements k3.p {

    /* renamed from: a, reason: collision with root package name */
    public boolean f526a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f527b;

    /* renamed from: c, reason: collision with root package name */
    public Object f528c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f529d;

    public d(Z z5, String str) {
        this.f529d = z5;
        Preconditions.checkNotEmpty(str);
        this.f527b = str;
    }

    @Override // k3.p
    public F B(int i10, int i11) {
        SparseArray sparseArray = (SparseArray) this.f529d;
        k3.p pVar = (k3.p) this.f527b;
        if (i11 != 3) {
            this.f526a = true;
            return pVar.B(i10, i11);
        }
        H3.o oVar = (H3.o) sparseArray.get(i10);
        if (oVar != null) {
            return oVar;
        }
        H3.o oVar2 = new H3.o(pVar.B(i10, i11), (H3.k) this.f528c);
        sparseArray.put(i10, oVar2);
        return oVar2;
    }

    public void a() {
        K k10 = (K) this.f529d;
        if (this.f526a) {
            k10.c(new a(0, this));
            this.f526a = false;
        }
    }

    public boolean b(String str, String str2) {
        synchronized (this) {
            try {
                if (!((Qd.e) ((AtomicMarkableReference) this.f527b).getReference()).b(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.f527b;
                atomicMarkableReference.set((Qd.e) atomicMarkableReference.getReference(), true);
                a aVar = new a(8, this);
                AtomicReference atomicReference = (AtomicReference) this.f528c;
                while (!atomicReference.compareAndSet(null, aVar)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                ((Pd.e) ((Ud.c) this.f529d).f16225d).f12447b.a(aVar);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String c() {
        if (!this.f526a) {
            this.f526a = true;
            Z z5 = (Z) this.f529d;
            this.f528c = z5.F().getString((String) this.f527b, null);
        }
        return (String) this.f528c;
    }

    public void d(String str) {
        SharedPreferences.Editor edit = ((Z) this.f529d).F().edit();
        edit.putString((String) this.f527b, str);
        edit.apply();
        this.f528c = str;
    }

    @Override // k3.p
    public void q(y yVar) {
        ((k3.p) this.f527b).q(yVar);
    }

    @Override // k3.p
    public void y() {
        SparseArray sparseArray = (SparseArray) this.f529d;
        ((k3.p) this.f527b).y();
        if (this.f526a) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                ((H3.o) sparseArray.valueAt(i10)).i();
            }
        }
    }

    public d(k3.p pVar, H3.k kVar) {
        this.f527b = pVar;
        this.f528c = kVar;
        this.f529d = new SparseArray();
    }

    public d(Context context, Looper looper, Looper looper2, C c2, I i10) {
        this.f527b = context.getApplicationContext();
        this.f529d = i10.a(looper, null);
        this.f528c = new c(this, i10.a(looper2, null), c2);
    }

    public d(Ud.c cVar, boolean z5) {
        this.f529d = cVar;
        this.f528c = new AtomicReference(null);
        this.f526a = z5;
        this.f527b = new AtomicMarkableReference(new Qd.e(z5 ? JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE : 1024), false);
    }
}
