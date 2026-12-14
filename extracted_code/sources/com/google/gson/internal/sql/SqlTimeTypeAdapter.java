package com.google.gson.internal.sql;

import Rh.C;
import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
final class SqlTimeTypeAdapter extends x {

    /* renamed from: b, reason: collision with root package name */
    public static final y f33316b = new y() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            if (typeToken.getRawType() == Time.class) {
                return new SqlTimeTypeAdapter(0);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f33317a;

    public /* synthetic */ SqlTimeTypeAdapter(int i10) {
        this();
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        Time time;
        if (aVar.l() == 9) {
            aVar.i();
            return null;
        }
        String W02 = aVar.W0();
        try {
            synchronized (this) {
                time = new Time(this.f33317a.parse(W02).getTime());
            }
            return time;
        } catch (ParseException e10) {
            StringBuilder v10 = C.v("Failed parsing '", W02, "' as SQL Time; at path ");
            v10.append(aVar.d(true));
            throw new r(v10.toString(), e10);
        }
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            bVar.e();
            return;
        }
        synchronized (this) {
            format = this.f33317a.format((Date) time);
        }
        bVar.l(format);
    }

    private SqlTimeTypeAdapter() {
        this.f33317a = new SimpleDateFormat("hh:mm:ss a");
    }
}
