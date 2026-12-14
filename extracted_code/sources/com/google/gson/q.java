package com.google.gson;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class q extends l {

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f33344a;

    public q(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f33344a = bool;
    }

    public static boolean t(q qVar) {
        Serializable serializable = qVar.f33344a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        Serializable serializable = qVar.f33344a;
        Serializable serializable2 = this.f33344a;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (t(this) && t(qVar)) {
            return n().longValue() == qVar.n().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        double doubleValue = n().doubleValue();
        double doubleValue2 = qVar.n().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public final boolean f() {
        Serializable serializable = this.f33344a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(r());
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f33344a;
        if (serializable == null) {
            return 31;
        }
        if (t(this)) {
            doubleToLongBits = n().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(n().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final Number n() {
        Serializable serializable = this.f33344a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new com.google.gson.internal.f((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final String r() {
        Serializable serializable = this.f33344a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return n().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final boolean s() {
        return this.f33344a instanceof Boolean;
    }

    public final boolean w() {
        return this.f33344a instanceof Number;
    }

    public q(Number number) {
        Objects.requireNonNull(number);
        this.f33344a = number;
    }

    public q(String str) {
        Objects.requireNonNull(str);
        this.f33344a = str;
    }
}
