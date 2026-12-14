package E6;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Class f4061a;

    /* renamed from: b, reason: collision with root package name */
    public final List f4062b;

    /* renamed from: c, reason: collision with root package name */
    public final Q6.a f4063c;

    /* renamed from: d, reason: collision with root package name */
    public final Q1.d f4064d;

    /* renamed from: e, reason: collision with root package name */
    public final String f4065e;

    public k(Class cls, Class cls2, Class cls3, List list, Q6.a aVar, Q1.d dVar) {
        this.f4061a = cls;
        this.f4062b = list;
        this.f4063c = aVar;
        this.f4064d = dVar;
        this.f4065e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b7, code lost:
    
        if (r0 == 3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r2 != 2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b9, code lost:
    
        if (r0 == 1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final E6.E a(int r17, int r18, C3.h r19, C6.i r20, com.bumptech.glide.load.data.g r21) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.k.a(int, int, C3.h, C6.i, com.bumptech.glide.load.data.g):E6.E");
    }

    public final E b(com.bumptech.glide.load.data.g gVar, int i10, int i11, C6.i iVar, List list) {
        List list2 = this.f4062b;
        int size = list2.size();
        E e10 = null;
        for (int i12 = 0; i12 < size; i12++) {
            C6.k kVar = (C6.k) list2.get(i12);
            try {
                if (kVar.b(gVar.d(), iVar)) {
                    e10 = kVar.a(gVar.d(), i10, i11, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e11) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(kVar);
                }
                list.add(e11);
            }
            if (e10 != null) {
                break;
            }
        }
        if (e10 != null) {
            return e10;
        }
        throw new z(this.f4065e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f4061a + ", decoders=" + this.f4062b + ", transcoder=" + this.f4063c + '}';
    }
}
