package b5;

import Vl.InterfaceC1021l;
import Vl.p;
import Vl.w;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b5.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1476l extends AbstractC1474j {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2093y f22845a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f22846b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1021l f22847c;

    public C1476l(InterfaceC1021l interfaceC1021l, File file, AbstractC2093y abstractC2093y) {
        this.f22845a = abstractC2093y;
        this.f22847c = interfaceC1021l;
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("cacheDirectory must be a directory.");
        }
    }

    @Override // b5.AbstractC1474j
    public final AbstractC2093y a() {
        return this.f22845a;
    }

    @Override // b5.AbstractC1474j
    public final synchronized InterfaceC1021l b() {
        InterfaceC1021l interfaceC1021l;
        try {
            if (this.f22846b) {
                throw new IllegalStateException("closed");
            }
            interfaceC1021l = this.f22847c;
            if (interfaceC1021l == null) {
                w wVar = p.f17179a;
                Intrinsics.checkNotNull(null);
                wVar.l(null);
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC1021l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f22846b = true;
        InterfaceC1021l interfaceC1021l = this.f22847c;
        if (interfaceC1021l != null) {
            n5.f.a(interfaceC1021l);
        }
    }
}
