package lj;

import com.google.android.gms.internal.measurement.M8;
import dc.RunnableC2926o0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class o extends M8 {

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f51517i = Logger.getLogger(o.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f51518b;

    /* renamed from: c, reason: collision with root package name */
    public final String f51519c;

    /* renamed from: d, reason: collision with root package name */
    public final h f51520d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f51521e;

    /* renamed from: f, reason: collision with root package name */
    public l f51522f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f51523g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f51524h;

    static {
        Dl.e eVar = new Dl.e();
        eVar.put("connect", 1);
        eVar.put("connect_error", 1);
        eVar.put("disconnect", 1);
        eVar.put("disconnecting", 1);
        eVar.put("newListener", 1);
        eVar.put("removeListener", 1);
    }

    public o(h hVar, String str, C4166a c4166a) {
        super(1);
        this.f51521e = new HashMap();
        this.f51523g = new LinkedList();
        this.f51524h = new LinkedList();
        this.f51520d = hVar;
        this.f51519c = str;
    }

    public static Object[] l(JSONArray jSONArray) {
        Object obj;
        int length = jSONArray.length();
        Object[] objArr = new Object[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj2 = null;
            try {
                obj = jSONArray.get(i10);
            } catch (JSONException e10) {
                f51517i.log(Level.WARNING, "An error occured while retrieving data from JSONArray", (Throwable) e10);
                obj = null;
            }
            if (!JSONObject.NULL.equals(obj)) {
                obj2 = obj;
            }
            objArr[i10] = obj2;
        }
        return objArr;
    }

    public final void g() {
        l lVar = this.f51522f;
        if (lVar != null) {
            Iterator<E> it = lVar.iterator();
            while (it.hasNext()) {
                ((j) it.next()).destroy();
            }
            this.f51522f = null;
        }
        h hVar = this.f51520d;
        synchronized (hVar.f51504p) {
            try {
                Iterator it2 = hVar.f51504p.values().iterator();
                while (it2.hasNext()) {
                    if (((o) it2.next()).f51522f != null) {
                        h.f51491r.fine("socket is still active, skipping close");
                        return;
                    }
                }
                h.f51491r.fine("disconnect");
                hVar.f51493c = true;
                hVar.f51494d = false;
                if (hVar.f51505q != 3) {
                    hVar.g();
                }
                hVar.f51497g.f50719c = 0;
                hVar.f51505q = 1;
                g gVar = hVar.m;
                if (gVar != null) {
                    C4979a.a(new nj.d(gVar, 3));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(tj.e eVar) {
        n nVar = (n) this.f51521e.remove(Integer.valueOf(eVar.f55243b));
        Logger logger = f51517i;
        if (nVar != null) {
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("calling ack %s with %s", Integer.valueOf(eVar.f55243b), eVar.f55245d));
            }
            C4979a.a(new RunnableC2926o0(10, nVar, l((JSONArray) eVar.f55245d)));
            return;
        }
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("bad ack " + eVar.f55243b);
        }
    }

    public final void i(String str) {
        Logger logger = f51517i;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("close (" + str + ")");
        }
        this.f51518b = false;
        a("disconnect", str);
    }

    public final void j() {
        this.f51518b = true;
        LinkedList linkedList = this.f51524h;
        LinkedList linkedList2 = this.f51523g;
        while (true) {
            List list = (List) linkedList2.poll();
            if (list == null) {
                break;
            } else {
                a((String) list.get(0), list.toArray());
            }
        }
        linkedList2.clear();
        while (true) {
            tj.e eVar = (tj.e) linkedList.poll();
            if (eVar == null) {
                linkedList.clear();
                a("connect", new Object[0]);
                return;
            } else {
                eVar.f55244c = this.f51519c;
                this.f51520d.h(eVar);
            }
        }
    }

    public final void k(tj.e eVar) {
        ArrayList arrayList = new ArrayList(Arrays.asList(l((JSONArray) eVar.f55245d)));
        Logger logger = f51517i;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("emitting event %s", arrayList));
        }
        if (eVar.f55243b >= 0) {
            logger.fine("attaching ack callback to event");
            arrayList.add(new n(new boolean[]{false}, eVar.f55243b, this));
        }
        if (!this.f51518b) {
            this.f51523g.add(arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            a(arrayList.remove(0).toString(), arrayList.toArray());
        }
    }
}
