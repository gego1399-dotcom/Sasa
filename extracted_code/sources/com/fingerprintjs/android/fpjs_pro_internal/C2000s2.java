package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.raw_signal_providers.file_timestamps.FileTimestamps;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "", "", "b", "()Ljava/util/Map;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.s2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C2000s2 extends Lambda implements Function0<Map<String, Long[]>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28418d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28419e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2004t2 f28420c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2000s2(C2004t2 c2004t2) {
        super(0);
        this.f28420c = c2004t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Long[]> b() {
        Object settopp6481;
        C2004t2 c2004t2 = this.f28420c;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i10 = C2004t2.f28440c;
            int i11 = ((i10 ^ 47) + ((i10 & 47) << 1)) % 128;
            List<P28427> list = c2004t2.f28442b;
            C2004t2.f28440c = (((i11 | 101) << 1) - (i11 ^ 101)) % 128;
            int i12 = f28419e;
            f28418d = ((i12 ^ 23) + ((i12 & 23) << 1)) % 128;
            for (P28427 p28427 : list) {
                int i13 = f28418d;
                f28419e = (((i13 | 17) << 1) - (i13 ^ 17)) % 128;
                String valueOf = String.valueOf(p28427.a());
                bh bhVar = c2004t2.f28441a;
                String vD14832N6715 = p28427.vD14832N6715();
                if (!C1925c1.a()) {
                    throw new C1920b1(null, null, 3, null);
                }
                FileTimestamps component5 = bhVar.component5(vD14832N6715);
                linkedHashMap.put(valueOf, component5 != null ? new Long[]{Long.valueOf(((Long) FileTimestamps.b(new Object[]{component5}, G2.a(), G2.a(), 1844385793, G2.a(), G2.a(), -1844385793)).longValue()), Long.valueOf(((Long) FileTimestamps.b(new Object[]{component5}, G2.a(), G2.a(), -1003895096, G2.a(), G2.a(), 1003895097)).longValue()), Long.valueOf(component5.a())} : null);
            }
            settopp6481 = new component8(linkedHashMap);
        } catch (Throwable th2) {
            settopp6481 = new setTopP6481(th2);
        }
        if (settopp6481 instanceof component8) {
            int i14 = f28419e;
            V v10 = ((component8) settopp6481).component9;
            f28418d = (i14 + 63) % 128;
            return (Map) v10;
        }
        if (!(settopp6481 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        int i15 = f28418d;
        int i16 = (i15 ^ 55) + ((i15 & 55) << 1);
        f28419e = i16 % 128;
        if (i16 % 2 != 0) {
            throw ((Throwable) ((setTopP6481) settopp6481).vD14832N6715);
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Map<String, Long[]> invoke() {
        f28418d = (f28419e + 57) % 128;
        Map<String, Long[]> b7 = b();
        f28419e = (f28418d + 111) % 128;
        return b7;
    }
}
