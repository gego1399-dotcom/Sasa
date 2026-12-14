package com.pichillilorenzo.flutter_inappwebview_android.types;

import j0.f;

/* loaded from: classes4.dex */
public enum NavigationActionPolicy {
    CANCEL(0),
    ALLOW(1);

    private final int value;

    NavigationActionPolicy(int i10) {
        this.value = i10;
    }

    public static NavigationActionPolicy fromValue(int i10) {
        for (NavigationActionPolicy navigationActionPolicy : values()) {
            if (i10 == navigationActionPolicy.value) {
                return navigationActionPolicy;
            }
        }
        throw new IllegalArgumentException(f.f(i10, "No enum constant: "));
    }

    public boolean equalsValue(int i10) {
        return this.value == i10;
    }

    public int rawValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.value);
    }
}
