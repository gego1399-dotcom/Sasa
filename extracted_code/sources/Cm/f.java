package Cm;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class f implements Am.b, Serializable {
    public Object readResolve() throws ObjectStreamException {
        return Am.d.c("NOP");
    }
}
