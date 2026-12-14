package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e extends o {
    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        Xj.h i10 = module.i();
        i10.getClass();
        return i10.r(Xj.j.CHAR);
    }

    @Override // Ek.g
    public final String toString() {
        String valueOf;
        Object obj = this.f4298a;
        Integer valueOf2 = Integer.valueOf(((Character) obj).charValue());
        char charValue = ((Character) obj).charValue();
        if (charValue == '\b') {
            valueOf = "\\b";
        } else if (charValue == '\t') {
            valueOf = "\\t";
        } else if (charValue == '\n') {
            valueOf = "\\n";
        } else if (charValue == '\f') {
            valueOf = "\\f";
        } else if (charValue == '\r') {
            valueOf = "\\r";
        } else {
            byte type = (byte) Character.getType(charValue);
            valueOf = (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? "?" : String.valueOf(charValue);
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{valueOf2, valueOf}, 2));
    }
}
