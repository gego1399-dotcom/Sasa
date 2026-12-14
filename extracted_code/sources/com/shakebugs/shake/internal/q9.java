package com.shakebugs.shake.internal;

import com.deliveryhero.persistence.cache.CacheData;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public final class q9 implements r9 {
    private final Date b(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZZZZZ", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        if (str != null) {
            try {
                Date parse = simpleDateFormat.parse(str);
                Long valueOf = parse != null ? Long.valueOf(parse.getTime()) : null;
                if (valueOf != null) {
                    return new Date(valueOf.longValue());
                }
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    @Override // com.shakebugs.shake.internal.r9
    public p9 a(String str) {
        if (b(str) == null) {
            return new p9(0, null, 3, null);
        }
        double floor = Math.floor((new Date().getTime() - r6.getTime()) / 1000.0d);
        int floor2 = (int) Math.floor(floor / CacheData.ONE_YEAR_IN_SECONDS);
        if (floor2 >= 1) {
            return new p9(floor2, Param.f34046Y);
        }
        int floor3 = (int) Math.floor(floor / 2592000);
        if (floor3 >= 1) {
            return new p9(floor3, "mo");
        }
        int floor4 = (int) Math.floor(floor / RemoteMessageConst.DEFAULT_TTL);
        if (floor4 >= 1) {
            return new p9(floor4, "d");
        }
        int floor5 = (int) Math.floor(floor / 3600);
        if (floor5 >= 1) {
            return new p9(floor5, "h");
        }
        int floor6 = (int) Math.floor(floor / 60);
        return floor6 >= 1 ? new p9(floor6, "m") : new p9(floor6, "Now");
    }
}
