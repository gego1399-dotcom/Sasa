package gd;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class t implements s, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public transient Object f45309a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final s f45310b;

    /* renamed from: c, reason: collision with root package name */
    public volatile transient boolean f45311c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object f45312d;

    public t(s sVar) {
        sVar.getClass();
        this.f45310b = sVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.f45309a = new Object();
    }

    @Override // gd.s
    public final Object get() {
        if (!this.f45311c) {
            synchronized (this.f45309a) {
                try {
                    if (!this.f45311c) {
                        Object obj = this.f45310b.get();
                        this.f45312d = obj;
                        this.f45311c = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f45312d;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (this.f45311c) {
            obj = "<supplier that returned " + this.f45312d + ">";
        } else {
            obj = this.f45310b;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
