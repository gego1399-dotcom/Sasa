package com.google.gson.internal.bind;

import Rh.C;
import com.google.gson.r;
import com.google.gson.x;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends x {

    /* renamed from: a, reason: collision with root package name */
    public final b f33205a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f33206b;

    public DefaultDateTypeAdapter(b bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f33206b = arrayList;
        Objects.requireNonNull(bVar);
        this.f33205a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (com.google.gson.internal.e.a()) {
            arrayList.add(com.bumptech.glide.d.E(i10, i11));
        }
    }

    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        Date b7;
        if (aVar.l() == 9) {
            aVar.i();
            return null;
        }
        String W02 = aVar.W0();
        synchronized (this.f33206b) {
            try {
                Iterator it = this.f33206b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            b7 = Oe.a.b(W02, new ParsePosition(0));
                            break;
                        } catch (ParseException e10) {
                            StringBuilder v10 = C.v("Failed parsing '", W02, "' as Date; at path ");
                            v10.append(aVar.d(true));
                            throw new r(v10.toString(), e10);
                        }
                    }
                    try {
                        b7 = ((DateFormat) it.next()).parse(W02);
                    } catch (ParseException unused) {
                    }
                }
            } finally {
            }
        }
        return this.f33205a.c(b7);
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            bVar.e();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f33206b.get(0);
        synchronized (this.f33206b) {
            format = dateFormat.format(date);
        }
        bVar.l(format);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.f33206b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public DefaultDateTypeAdapter(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f33206b = arrayList;
        Objects.requireNonNull(bVar);
        this.f33205a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }
}
