package c5;

import java.io.Closeable;
import kotlin.Unit;
import kotlin.text.Regex;

/* renamed from: c5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1583b implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final C1582a f23547a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585d f23549c;

    public C1583b(C1585d c1585d, C1582a c1582a) {
        this.f23549c = c1585d;
        this.f23547a = c1582a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f23548b) {
            return;
        }
        this.f23548b = true;
        C1585d c1585d = this.f23549c;
        synchronized (c1585d) {
            try {
                C1582a c1582a = this.f23547a;
                int i10 = c1582a.f23545h - 1;
                c1582a.f23545h = i10;
                if (i10 == 0 && c1582a.f23543f) {
                    Regex regex = C1585d.f23551q;
                    c1585d.j(c1582a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
