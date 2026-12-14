package Nk;

import Mk.C;
import Ok.g;
import Ok.j;
import Rj.InterfaceC0850f;
import Rk.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.w;
import nk.o;
import uk.Q;
import zk.C5435f;

/* loaded from: classes4.dex */
public final /* synthetic */ class b extends h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10849a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, int i11, Object obj) {
        super(i10, obj);
        this.f10849a = i11;
    }

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        switch (this.f10849a) {
            case 0:
                return "loadResource";
            case 1:
                return "simpleType";
            case 2:
                return "getValueClassPropertyType";
            case 3:
                return "<init>";
            case 4:
                return "prepareType";
            case 5:
                return "searchMethodsByNameWithoutBuiltinMagic";
            default:
                return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        switch (this.f10849a) {
        }
        return w.f50902a.b(o.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        switch (this.f10849a) {
            case 0:
                return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
            case 1:
                return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
            case 2:
                return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
            case 3:
                return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
            case 4:
                return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
            case 5:
                return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
            default:
                return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f10849a) {
            case 0:
                String p02 = (String) obj;
                Intrinsics.d(p02, "p0");
                ((e) this.receiver).getClass();
                return e.a(p02);
            case 1:
                Q p03 = (Q) obj;
                Intrinsics.d(p03, "p0");
                return ((C) this.receiver).d(p03, true);
            case 2:
                C5435f p04 = (C5435f) obj;
                Intrinsics.d(p04, "p0");
                return ((j) this.receiver).z(p04);
            case 3:
                f p05 = (f) obj;
                Intrinsics.d(p05, "p0");
                return new g((j) this.receiver, p05);
            case 4:
                Tk.c p06 = (Tk.c) obj;
                Intrinsics.d(p06, "p0");
                return ((Rk.e) this.receiver).a(p06);
            case 5:
                C5435f p07 = (C5435f) obj;
                Intrinsics.d(p07, "p0");
                return o.v((o) this.receiver, p07);
            default:
                C5435f p08 = (C5435f) obj;
                Intrinsics.d(p08, "p0");
                return o.w((o) this.receiver, p08);
        }
    }
}
