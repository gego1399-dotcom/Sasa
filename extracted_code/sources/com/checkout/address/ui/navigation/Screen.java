package com.checkout.address.ui.navigation;

import Rj.InterfaceC0848d;
import c6.C1595h;
import com.checkout.components.ui.model.CountryPickerType;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import l7.d;
import sl.g;
import sl.i;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5129B;
import wl.t0;
import za.f;

@g
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00162\u00020\u0001:\u0004\u0017\u0018\u0019\u001aB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u0003\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/checkout/address/ui/navigation/Screen;", "", "", "seen0", "", "route", "Lwl/t0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lwl/t0;)V", "self", "Lvl/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self", "(Lcom/checkout/address/ui/navigation/Screen;Lvl/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "getRoute", "()Ljava/lang/String;", "Companion", "CountryPicker", "StatePicker", "AddressEdit", "com/checkout/components/address/Q", "Lcom/checkout/address/ui/navigation/Screen$AddressEdit;", "Lcom/checkout/address/ui/navigation/Screen$CountryPicker;", "Lcom/checkout/address/ui/navigation/Screen$StatePicker;", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class Screen {
    public static final int $stable = 0;
    public static final d Companion = new d();

    /* renamed from: b, reason: collision with root package name */
    private static final Lazy f25638b = LazyKt.a(j.f50883a, new C1595h(24));

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String route;

    @g
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/checkout/address/ui/navigation/Screen$AddressEdit;", "Lcom/checkout/address/ui/navigation/Screen;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AddressEdit extends Screen {
        public static final int $stable = 0;
        public static final AddressEdit INSTANCE = new AddressEdit();

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Lazy f25640c = LazyKt.a(j.f50883a, new C1595h(25));

        private AddressEdit() {
            super("ckoAddressEdit", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer a() {
            return new C5129B("com.checkout.address.ui.navigation.Screen.AddressEdit", INSTANCE, new Annotation[0]);
        }

        public final boolean equals(Object other) {
            return this == other || (other instanceof AddressEdit);
        }

        public final int hashCode() {
            return 1821136145;
        }

        public final KSerializer serializer() {
            return (KSerializer) f25640c.getValue();
        }

        public final String toString() {
            return "AddressEdit";
        }
    }

    @g
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0017¨\u0006)"}, d2 = {"Lcom/checkout/address/ui/navigation/Screen$CountryPicker;", "Lcom/checkout/address/ui/navigation/Screen;", "Lcom/checkout/components/ui/model/CountryPickerType;", "type", "<init>", "(Lcom/checkout/components/ui/model/CountryPickerType;)V", "", "seen0", "", "route", "Lwl/t0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/checkout/components/ui/model/CountryPickerType;Lwl/t0;)V", "self", "Lvl/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$address_standardRelease", "(Lcom/checkout/address/ui/navigation/Screen$CountryPicker;Lvl/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lcom/checkout/components/ui/model/CountryPickerType;", "copy", "(Lcom/checkout/components/ui/model/CountryPickerType;)Lcom/checkout/address/ui/navigation/Screen$CountryPicker;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lcom/checkout/components/ui/model/CountryPickerType;", "getType", "Companion", "$serializer", "com/checkout/address/ui/navigation/b", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CountryPicker extends Screen {
        public static final int $stable = 0;
        public static final b Companion = new b();

        /* renamed from: d, reason: collision with root package name */
        private static final Lazy[] f25641d = {null, LazyKt.a(j.f50883a, new C1595h(26))};

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final CountryPickerType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CountryPicker(int i10, String str, CountryPickerType countryPickerType, t0 t0Var) {
            super(i10, str, t0Var);
            if (3 != (i10 & 3)) {
                AbstractC5155i0.j(i10, 3, Screen$CountryPicker$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.type = countryPickerType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KSerializer b() {
            CountryPickerType[] values = CountryPickerType.values();
            Intrinsics.d(values, "values");
            return new C5129B("com.checkout.components.ui.model.CountryPickerType", values);
        }

        public static CountryPicker copy$default(CountryPicker countryPicker, CountryPickerType type, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                type = countryPicker.type;
            }
            countryPicker.getClass();
            Intrinsics.d(type, "type");
            return new CountryPicker(type);
        }

        public static final /* synthetic */ void write$Self$address_standardRelease(CountryPicker self, InterfaceC5073b output, SerialDescriptor serialDesc) {
            Screen.write$Self(self, output, serialDesc);
            ((f) output).K(serialDesc, 1, (i) f25641d[1].getValue(), self.type);
        }

        /* renamed from: component1, reason: from getter */
        public final CountryPickerType getType() {
            return this.type;
        }

        public final CountryPicker copy(CountryPickerType type) {
            Intrinsics.d(type, "type");
            return new CountryPicker(type);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CountryPicker) && this.type == ((CountryPicker) other).type;
        }

        public final CountryPickerType getType() {
            return this.type;
        }

        public final int hashCode() {
            return this.type.hashCode();
        }

        public final String toString() {
            return "CountryPicker(type=" + this.type + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CountryPicker(CountryPickerType type) {
            super("ckoCountryPicker", null);
            Intrinsics.d(type, "type");
            this.type = type;
        }
    }

    @g
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/checkout/address/ui/navigation/Screen$StatePicker;", "Lcom/checkout/address/ui/navigation/Screen;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StatePicker extends Screen {
        public static final int $stable = 0;
        public static final StatePicker INSTANCE = new StatePicker();

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Lazy f25643c = LazyKt.a(j.f50883a, new C1595h(27));

        private StatePicker() {
            super("ckoStatePicker", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer a() {
            return new C5129B("com.checkout.address.ui.navigation.Screen.StatePicker", INSTANCE, new Annotation[0]);
        }

        public final boolean equals(Object other) {
            return this == other || (other instanceof StatePicker);
        }

        public final int hashCode() {
            return -771726;
        }

        public final KSerializer serializer() {
            return (KSerializer) f25643c.getValue();
        }

        public final String toString() {
            return "StatePicker";
        }
    }

    public /* synthetic */ Screen(int i10, String str, t0 t0Var) {
        this.route = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer a() {
        x xVar = w.f50902a;
        return new sl.f("com.checkout.address.ui.navigation.Screen", xVar.b(Screen.class), new InterfaceC0848d[]{xVar.b(AddressEdit.class), xVar.b(CountryPicker.class), xVar.b(StatePicker.class)}, new KSerializer[]{new C5129B("com.checkout.address.ui.navigation.Screen.AddressEdit", AddressEdit.INSTANCE, new Annotation[0]), Screen$CountryPicker$$serializer.INSTANCE, new C5129B("com.checkout.address.ui.navigation.Screen.StatePicker", StatePicker.INSTANCE, new Annotation[0])}, new Annotation[0]);
    }

    public static final /* synthetic */ void write$Self(Screen self, InterfaceC5073b output, SerialDescriptor serialDesc) {
        ((f) output).L(serialDesc, 0, self.route);
    }

    public final String getRoute() {
        return this.route;
    }

    public Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.route = str;
    }
}
