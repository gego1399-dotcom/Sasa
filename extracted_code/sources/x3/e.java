package X3;

import V2.r;
import V3.W;
import android.os.Bundle;
import androidx.room.I;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import nc.C4417u;
import sl.InterfaceC4815a;
import zl.AbstractC5440a;

/* loaded from: classes3.dex */
public final class e extends I {

    /* renamed from: b, reason: collision with root package name */
    public final r f18250b;

    /* renamed from: c, reason: collision with root package name */
    public int f18251c;

    /* renamed from: d, reason: collision with root package name */
    public String f18252d;

    /* renamed from: e, reason: collision with root package name */
    public final C4417u f18253e;

    public e(Bundle bundle, LinkedHashMap linkedHashMap) {
        super(27);
        this.f18251c = -1;
        this.f18252d = "";
        this.f18253e = AbstractC5440a.f59243a;
        this.f18250b = new r(4, bundle, linkedHashMap);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object A(InterfaceC4815a deserializer) {
        Intrinsics.d(deserializer, "deserializer");
        return a2();
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final boolean D() {
        String key = this.f18252d;
        r rVar = this.f18250b;
        rVar.getClass();
        Intrinsics.d(key, "key");
        W w6 = (W) ((LinkedHashMap) rVar.f16521c).get(key);
        return (w6 != null ? w6.a((Bundle) rVar.f16520b, key) : null) != null;
    }

    @Override // androidx.room.I
    public final Object M0() {
        return a2();
    }

    public final Object a2() {
        String key = this.f18252d;
        r rVar = this.f18250b;
        rVar.getClass();
        Intrinsics.d(key, "key");
        W w6 = (W) ((LinkedHashMap) rVar.f16521c).get(key);
        Object a2 = w6 != null ? w6.a((Bundle) rVar.f16520b, key) : null;
        if (a2 != null) {
            return a2;
        }
        throw new IllegalStateException(("Unexpected null value for non-nullable argument " + this.f18252d).toString());
    }

    @Override // vl.InterfaceC5072a
    public final C4417u d() {
        return this.f18253e;
    }

    @Override // vl.InterfaceC5072a
    public final int l(SerialDescriptor descriptor) {
        String key;
        r rVar;
        Intrinsics.d(descriptor, "descriptor");
        int i10 = this.f18251c;
        do {
            i10++;
            if (i10 >= descriptor.d()) {
                return -1;
            }
            key = descriptor.e(i10);
            rVar = this.f18250b;
            rVar.getClass();
            Intrinsics.d(key, "key");
        } while (!((Bundle) rVar.f16520b).containsKey(key));
        this.f18251c = i10;
        this.f18252d = key;
        return i10;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final Decoder n(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        if (d.f(descriptor)) {
            this.f18252d = descriptor.e(0);
            this.f18251c = 0;
        }
        return this;
    }
}
