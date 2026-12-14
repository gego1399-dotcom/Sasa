package wl;

import j6.C3927b;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;

/* renamed from: wl.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5129B implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57130a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f57131b;

    /* renamed from: c, reason: collision with root package name */
    public Object f57132c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f57133d;

    public C5129B(Object objectInstance, String str) {
        Intrinsics.d(objectInstance, "objectInstance");
        this.f57131b = objectInstance;
        this.f57132c = CollectionsKt.emptyList();
        this.f57133d = LazyKt.a(kotlin.j.f50883a, new C3927b(20, str, this));
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        int i10 = this.f57130a;
        Object obj = this.f57131b;
        switch (i10) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int b7 = decoder.b(getDescriptor());
                if (b7 >= 0 && b7 < enumArr.length) {
                    return enumArr[b7];
                }
                throw new sl.h(b7 + " is not among valid " + getDescriptor().h() + " enum values, values size is " + enumArr.length);
            default:
                SerialDescriptor descriptor = getDescriptor();
                InterfaceC5072a a2 = decoder.a(descriptor);
                int l10 = a2.l(getDescriptor());
                if (l10 != -1) {
                    throw new sl.h(j0.f.f(l10, "Unexpected index "));
                }
                Unit unit = Unit.INSTANCE;
                a2.c(descriptor);
                return obj;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.Lazy] */
    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        switch (this.f57130a) {
            case 0:
                return (SerialDescriptor) ((Lazy) this.f57133d).getValue();
            default:
                return (SerialDescriptor) this.f57133d.getValue();
        }
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object value) {
        switch (this.f57130a) {
            case 0:
                Enum value2 = (Enum) value;
                Intrinsics.d(value2, "value");
                Enum[] enumArr = (Enum[]) this.f57131b;
                int P5 = ArraysKt.P(enumArr, value2);
                if (P5 != -1) {
                    encoder.h(getDescriptor(), P5);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(value2);
                sb2.append(" is not a valid enum ");
                sb2.append(getDescriptor().h());
                sb2.append(", must be one of ");
                String arrays = Arrays.toString(enumArr);
                Intrinsics.c(arrays, "toString(...)");
                sb2.append(arrays);
                throw new sl.h(sb2.toString());
            default:
                Intrinsics.d(value, "value");
                encoder.a(getDescriptor()).c(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.f57130a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5129B(String str, Object objectInstance, Annotation[] annotationArr) {
        this(objectInstance, str);
        Intrinsics.d(objectInstance, "objectInstance");
        this.f57132c = ArraysKt.o(annotationArr);
    }

    public C5129B(String str, Enum[] values) {
        Intrinsics.d(values, "values");
        this.f57131b = values;
        this.f57133d = LazyKt.lazy(new C3927b(19, this, str));
    }
}
