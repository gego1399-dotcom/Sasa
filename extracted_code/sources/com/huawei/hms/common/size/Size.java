package com.huawei.hms.common.size;

import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.flutter.map.constants.Param;
import j0.f;

/* loaded from: classes4.dex */
public class Size {

    /* renamed from: a, reason: collision with root package name */
    private final int f33872a;

    /* renamed from: b, reason: collision with root package name */
    private final int f33873b;

    public Size(int i10, int i11) {
        this.f33872a = i10;
        this.f33873b = i11;
    }

    public static Size parseSize(String str) {
        try {
            int indexOf = str.indexOf(Param.f34045X);
            if (indexOf < 0) {
                indexOf = str.indexOf("*");
            }
            return new Size(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Size parses failed");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f33872a == size.f33872a && this.f33873b == size.f33873b) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.f33873b;
    }

    public final int getWidth() {
        return this.f33872a;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
    }

    public final String toString() {
        return f.g(this.f33872a, "Width is ", this.f33873b, " Height is ");
    }
}
