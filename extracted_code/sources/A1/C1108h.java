package a1;

/* renamed from: a1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1108h {

    /* renamed from: a, reason: collision with root package name */
    public final int f19627a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1108h) {
            return this.f19627a == ((C1108h) obj).f19627a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19627a);
    }

    public final String toString() {
        int i10 = this.f19627a;
        return i10 == 0 ? "Button" : i10 == 1 ? "Checkbox" : i10 == 2 ? "Switch" : i10 == 3 ? "RadioButton" : i10 == 4 ? "Tab" : i10 == 5 ? "Image" : i10 == 6 ? "DropdownList" : i10 == 7 ? "Picker" : i10 == 8 ? "Carousel" : "Unknown";
    }
}
