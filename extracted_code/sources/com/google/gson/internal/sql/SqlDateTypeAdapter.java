package com.google.gson.internal.sql;

import Rh.C;
import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
final class SqlDateTypeAdapter extends x {

    /* renamed from: b, reason: collision with root package name */
    public static final y f33314b = new y() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new SqlDateTypeAdapter(0);
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f33315a;

    public /* synthetic */ SqlDateTypeAdapter(int i10) {
        this();
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        java.util.Date parse;
        if (aVar.l() == 9) {
            aVar.i();
            return null;
        }
        String W02 = aVar.W0();
        try {
            synchronized (this) {
                parse = this.f33315a.parse(W02);
            }
            return new Date(parse.getTime());
        } catch (ParseException e10) {
            StringBuilder v10 = C.v("Failed parsing '", W02, "' as SQL Date; at path ");
            v10.append(aVar.d(true));
            throw new r(v10.toString(), e10);
        }
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            bVar.e();
            return;
        }
        synchronized (this) {
            format = this.f33315a.format((java.util.Date) date);
        }
        bVar.l(format);
    }

    private SqlDateTypeAdapter() {
        this.f33315a = new SimpleDateFormat("MMM d, yyyy");
    }
}
