package wl;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5159k0 implements SerialDescriptor, InterfaceC5162m {

    /* renamed from: a, reason: collision with root package name */
    public final String f57217a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC5133F f57218b;

    /* renamed from: c, reason: collision with root package name */
    public final int f57219c;

    /* renamed from: d, reason: collision with root package name */
    public int f57220d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f57221e;

    /* renamed from: f, reason: collision with root package name */
    public final List[] f57222f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f57223g;

    /* renamed from: h, reason: collision with root package name */
    public Object f57224h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f57225i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f57226j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f57227k;

    public C5159k0(String str, InterfaceC5133F interfaceC5133F, int i10) {
        this.f57217a = str;
        this.f57218b = interfaceC5133F;
        this.f57219c = i10;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f57221e = strArr;
        int i12 = this.f57219c;
        this.f57222f = new List[i12];
        this.f57223g = new boolean[i12];
        this.f57224h = kotlin.collections.t.f50853a;
        kotlin.j jVar = kotlin.j.f50883a;
        final int i13 = 0;
        this.f57225i = LazyKt.a(jVar, new Function0(this) { // from class: wl.j0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C5159k0 f57214b;

            {
                this.f57214b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i13) {
                    case 0:
                        InterfaceC5133F interfaceC5133F2 = this.f57214b.f57218b;
                        return (interfaceC5133F2 == null || (childSerializers = interfaceC5133F2.childSerializers()) == null) ? AbstractC5155i0.f57210b : childSerializers;
                    case 1:
                        InterfaceC5133F interfaceC5133F3 = this.f57214b.f57218b;
                        if (interfaceC5133F3 == null || (typeParametersSerializers = interfaceC5133F3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC5155i0.c(arrayList);
                    default:
                        C5159k0 c5159k0 = this.f57214b;
                        return Integer.valueOf(AbstractC5155i0.e(c5159k0, (SerialDescriptor[]) c5159k0.f57226j.getValue()));
                }
            }
        });
        final int i14 = 1;
        this.f57226j = LazyKt.a(jVar, new Function0(this) { // from class: wl.j0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C5159k0 f57214b;

            {
                this.f57214b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i14) {
                    case 0:
                        InterfaceC5133F interfaceC5133F2 = this.f57214b.f57218b;
                        return (interfaceC5133F2 == null || (childSerializers = interfaceC5133F2.childSerializers()) == null) ? AbstractC5155i0.f57210b : childSerializers;
                    case 1:
                        InterfaceC5133F interfaceC5133F3 = this.f57214b.f57218b;
                        if (interfaceC5133F3 == null || (typeParametersSerializers = interfaceC5133F3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC5155i0.c(arrayList);
                    default:
                        C5159k0 c5159k0 = this.f57214b;
                        return Integer.valueOf(AbstractC5155i0.e(c5159k0, (SerialDescriptor[]) c5159k0.f57226j.getValue()));
                }
            }
        });
        final int i15 = 2;
        this.f57227k = LazyKt.a(jVar, new Function0(this) { // from class: wl.j0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C5159k0 f57214b;

            {
                this.f57214b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i15) {
                    case 0:
                        InterfaceC5133F interfaceC5133F2 = this.f57214b.f57218b;
                        return (interfaceC5133F2 == null || (childSerializers = interfaceC5133F2.childSerializers()) == null) ? AbstractC5155i0.f57210b : childSerializers;
                    case 1:
                        InterfaceC5133F interfaceC5133F3 = this.f57214b.f57218b;
                        if (interfaceC5133F3 == null || (typeParametersSerializers = interfaceC5133F3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC5155i0.c(arrayList);
                    default:
                        C5159k0 c5159k0 = this.f57214b;
                        return Integer.valueOf(AbstractC5155i0.e(c5159k0, (SerialDescriptor[]) c5159k0.f57226j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // wl.InterfaceC5162m
    public final Set a() {
        return this.f57224h.keySet();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        Integer num = (Integer) this.f57224h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return this.f57219c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        return this.f57221e[i10];
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Lazy] */
    public boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5159k0) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.areEqual(this.f57217a, serialDescriptor.h()) && Arrays.equals((SerialDescriptor[]) this.f57226j.getValue(), (SerialDescriptor[]) ((C5159k0) obj).f57226j.getValue())) {
                int d7 = serialDescriptor.d();
                int i11 = this.f57219c;
                if (i11 == d7) {
                    for (0; i10 < i11; i10 + 1) {
                        i10 = (Intrinsics.areEqual(g(i10).h(), serialDescriptor.g(i10).h()) && Intrinsics.areEqual(g(i10).l(), serialDescriptor.g(i10).l())) ? i10 + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        List list = this.f57222f[i10];
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor g(int i10) {
        return ((KSerializer[]) this.f57225i.getValue())[i10].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return CollectionsKt.emptyList();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f57217a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public int hashCode() {
        return ((Number) this.f57227k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        return this.f57223g[i10];
    }

    public final void j(String name, boolean z5) {
        Intrinsics.d(name, "name");
        int i10 = this.f57220d + 1;
        this.f57220d = i10;
        String[] strArr = this.f57221e;
        strArr[i10] = name;
        this.f57223g[i10] = z5;
        this.f57222f[i10] = null;
        if (i10 == this.f57219c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                hashMap.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f57224h = hashMap;
        }
    }

    public final void k(Annotation annotation) {
        Intrinsics.d(annotation, "annotation");
        int i10 = this.f57220d;
        List[] listArr = this.f57222f;
        List list = listArr[i10];
        if (list == null) {
            list = new ArrayList(1);
            listArr[this.f57220d] = list;
        }
        list.add(annotation);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public P4.y l() {
        return ul.k.f56473k;
    }

    public String toString() {
        return AbstractC5155i0.l(this);
    }
}
