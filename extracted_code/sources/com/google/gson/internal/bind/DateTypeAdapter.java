package com.google.gson.internal.bind;

import Rh.C;
import com.google.gson.i;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class DateTypeAdapter extends x {

    /* renamed from: b, reason: collision with root package name */
    public static final y f33203b = new y() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f33204a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f33204a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (com.google.gson.internal.e.a()) {
            arrayList.add(com.bumptech.glide.d.E(2, 2));
        }
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        if (aVar.l() == 9) {
            aVar.i();
            return null;
        }
        String W02 = aVar.W0();
        synchronized (this.f33204a) {
            try {
                Iterator it = this.f33204a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(W02);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return Oe.a.b(W02, new ParsePosition(0));
                } catch (ParseException e10) {
                    StringBuilder v10 = C.v("Failed parsing '", W02, "' as Date; at path ");
                    v10.append(aVar.d(true));
                    throw new r(v10.toString(), e10);
                }
            } finally {
            }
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
        DateFormat dateFormat = (DateFormat) this.f33204a.get(0);
        synchronized (this.f33204a) {
            format = dateFormat.format(date);
        }
        bVar.l(format);
    }
}
