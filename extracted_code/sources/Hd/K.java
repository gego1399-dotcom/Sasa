package hd;

import com.google.android.gms.internal.identity.C2111q;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public class K extends AbstractC3583o implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final transient q0 f46229d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f46230e;

    public K(q0 q0Var, int i10) {
        this.f46229d = q0Var;
        this.f46230e = i10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException(j0.f.f(readInt, "Invalid key count "));
        }
        Ll.g a2 = N.a();
        int i10 = 0;
        for (int i11 = 0; i11 < readInt; i11++) {
            Object readObject = objectInputStream.readObject();
            Objects.requireNonNull(readObject);
            int readInt2 = objectInputStream.readInt();
            if (readInt2 <= 0) {
                throw new InvalidObjectException(j0.f.f(readInt2, "Invalid value count "));
            }
            E z5 = J.z();
            for (int i12 = 0; i12 < readInt2; i12++) {
                Object readObject2 = objectInputStream.readObject();
                Objects.requireNonNull(readObject2);
                z5.b(readObject2);
            }
            a2.g(readObject, z5.g());
            i10 += readInt2;
        }
        try {
            q0 d7 = a2.d(true);
            C2111q c2111q = O.f46239a;
            c2111q.getClass();
            try {
                ((Field) c2111q.f29522b).set(this, d7);
                C2111q c2111q2 = O.f46240b;
                c2111q2.getClass();
                try {
                    ((Field) c2111q2.f29522b).set(this, Integer.valueOf(i10));
                } catch (IllegalAccessException e10) {
                    throw new AssertionError(e10);
                }
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            }
        } catch (IllegalArgumentException e12) {
            throw ((InvalidObjectException) new InvalidObjectException(e12.getMessage()).initCause(e12));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(a().size());
        for (Map.Entry entry : a().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    @Override // hd.AbstractC3582n
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // hd.AbstractC3582n
    public final Map c() {
        throw new AssertionError("should never be called");
    }

    @Override // hd.AbstractC3582n
    public final Set d() {
        throw new AssertionError("unreachable");
    }

    @Override // hd.AbstractC3582n
    public final Set e() {
        return this.f46229d.keySet();
    }

    @Override // hd.AbstractC3582n
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public N a() {
        return this.f46229d;
    }

    public final J g(Object obj) {
        J j10 = (J) this.f46229d.get(obj);
        if (j10 != null) {
            return j10;
        }
        F f6 = J.f46228b;
        return l0.f46302e;
    }
}
