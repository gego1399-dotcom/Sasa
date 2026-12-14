package io.sentry;

import java.io.Closeable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: classes.dex */
public interface ObjectReader extends Closeable {
    static Date J0(String str, ILogger iLogger) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    return Vb.c.z(str);
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException(Rh.C.p("timestamp is not millis format ", str));
                }
            } catch (Exception unused2) {
                return new Date(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
            }
        } catch (Exception e10) {
            iLogger.j(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", e10);
            return null;
        }
    }

    Object C0(ILogger iLogger, E e10);

    void D();

    void E(boolean z5);

    void F();

    void I0();

    void N();

    void N0();

    void P(ILogger iLogger, AbstractMap abstractMap, String str);

    Float S1();

    TimeZone U(ILogger iLogger);

    String W0();

    Object W1();

    Integer c1();

    ArrayList f2(ILogger iLogger, E e10);

    boolean hasNext();

    Long i1();

    Double k0();

    String l0();

    double nextDouble();

    float nextFloat();

    int nextInt();

    long nextLong();

    io.sentry.vendor.gson.stream.b peek();

    Date q0(ILogger iLogger);

    String q1();

    HashMap t1(ILogger iLogger, E e10);

    Boolean u0();
}
