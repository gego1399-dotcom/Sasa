package gi;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gi.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3386b extends Sh.t {

    /* renamed from: b, reason: collision with root package name */
    public static final C3386b f45389b = new C3386b(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45390a;

    public /* synthetic */ C3386b(int i10) {
        this.f45390a = i10;
    }

    @Override // Sh.t
    public Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        switch (this.f45390a) {
            case 1:
                if (b7 == -127) {
                    Long l10 = (Long) readValue(byteBuffer);
                    if (l10 != null) {
                        int longValue = (int) l10.longValue();
                        EnumC3382E.f45378b.getClass();
                        EnumC3382E[] values = EnumC3382E.values();
                        int length = values.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            EnumC3382E enumC3382E = values[i10];
                            if (enumC3382E.f45383a == longValue) {
                                break;
                            }
                        }
                        break;
                    }
                } else if (b7 == -126) {
                    Object readValue = readValue(byteBuffer);
                    List list = readValue instanceof List ? (List) readValue : null;
                    if (list != null) {
                        String str = (String) list.get(0);
                        Object obj = list.get(1);
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        break;
                    }
                } else if (b7 == -125) {
                    Object readValue2 = readValue(byteBuffer);
                    List list2 = readValue2 instanceof List ? (List) readValue2 : null;
                    if (list2 != null) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return super.readValueOfType(b7, byteBuffer);
    }

    @Override // Sh.t
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        switch (this.f45390a) {
            case 1:
                Intrinsics.d(stream, "stream");
                if (!(obj instanceof EnumC3382E)) {
                    if (!(obj instanceof C3391g)) {
                        if (!(obj instanceof C3384G)) {
                            super.writeValue(stream, obj);
                            break;
                        } else {
                            stream.write(131);
                            C3384G c3384g = (C3384G) obj;
                            writeValue(stream, CollectionsKt.listOf(c3384g.f45385a, c3384g.f45386b));
                            break;
                        }
                    } else {
                        stream.write(130);
                        writeValue(stream, ((C3391g) obj).a());
                        break;
                    }
                } else {
                    stream.write(129);
                    writeValue(stream, Long.valueOf(((EnumC3382E) obj).f45383a));
                    break;
                }
            default:
                super.writeValue(stream, obj);
                break;
        }
    }
}
