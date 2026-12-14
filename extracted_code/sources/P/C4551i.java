package p;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.widget.AbstractC1249q0;
import java.io.IOException;
import k.AbstractC3997a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import q.n;

/* renamed from: p.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4551i extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f53765e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f53766f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f53767a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f53768b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f53769c;

    /* renamed from: d, reason: collision with root package name */
    public Object f53770d;

    static {
        Class[] clsArr = {Context.class};
        f53765e = clsArr;
        f53766f = clsArr;
    }

    public C4551i(Context context) {
        super(context);
        this.f53769c = context;
        Object[] objArr = {context};
        this.f53767a = objArr;
        this.f53768b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        int i10;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        C4550h c4550h = new C4550h(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i10 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z5 = false;
        boolean z6 = false;
        String str = null;
        while (!z5) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i10) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z6 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z6 = false;
                        str = null;
                        eventType = xmlPullParser2.next();
                        i10 = 2;
                        z5 = z5;
                        z6 = z6;
                    } else if (name2.equals("group")) {
                        c4550h.f53743b = 0;
                        c4550h.f53744c = 0;
                        c4550h.f53745d = 0;
                        c4550h.f53746e = 0;
                        c4550h.f53747f = true;
                        c4550h.f53748g = true;
                    } else if (name2.equals("item")) {
                        if (!c4550h.f53749h) {
                            n nVar = c4550h.f53764z;
                            if (nVar == null || !nVar.f54194b.hasSubMenu()) {
                                c4550h.f53749h = true;
                                c4550h.b(c4550h.f53742a.add(c4550h.f53743b, c4550h.f53750i, c4550h.f53751j, c4550h.f53752k));
                            } else {
                                c4550h.f53749h = true;
                                c4550h.b(c4550h.f53742a.addSubMenu(c4550h.f53743b, c4550h.f53750i, c4550h.f53751j, c4550h.f53752k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        xmlPullParser2 = xmlPullParser;
                        z5 = true;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z5 = z5;
            } else {
                if (!z6) {
                    String name3 = xmlPullParser.getName();
                    boolean equals = name3.equals("group");
                    Context context = this.f53769c;
                    if (equals) {
                        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50293p);
                        c4550h.f53743b = obtainStyledAttributes.getResourceId(1, 0);
                        c4550h.f53744c = obtainStyledAttributes.getInt(3, 0);
                        c4550h.f53745d = obtainStyledAttributes.getInt(4, 0);
                        c4550h.f53746e = obtainStyledAttributes.getInt(5, 0);
                        c4550h.f53747f = obtainStyledAttributes.getBoolean(2, true);
                        c4550h.f53748g = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50294q);
                            c4550h.f53750i = obtainStyledAttributes2.getResourceId(2, 0);
                            c4550h.f53751j = (obtainStyledAttributes2.getInt(5, c4550h.f53744c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c4550h.f53745d) & 65535);
                            c4550h.f53752k = obtainStyledAttributes2.getText(7);
                            c4550h.f53753l = obtainStyledAttributes2.getText(8);
                            c4550h.m = obtainStyledAttributes2.getResourceId(0, 0);
                            String string = obtainStyledAttributes2.getString(9);
                            c4550h.n = string == null ? (char) 0 : string.charAt(0);
                            c4550h.f53754o = obtainStyledAttributes2.getInt(16, 4096);
                            String string2 = obtainStyledAttributes2.getString(10);
                            c4550h.f53755p = string2 == null ? (char) 0 : string2.charAt(0);
                            c4550h.f53756q = obtainStyledAttributes2.getInt(20, 4096);
                            if (obtainStyledAttributes2.hasValue(11)) {
                                c4550h.f53757r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c4550h.f53757r = c4550h.f53746e;
                            }
                            c4550h.f53758s = obtainStyledAttributes2.getBoolean(3, false);
                            c4550h.f53759t = obtainStyledAttributes2.getBoolean(4, c4550h.f53747f);
                            c4550h.u = obtainStyledAttributes2.getBoolean(1, c4550h.f53748g);
                            c4550h.f53760v = obtainStyledAttributes2.getInt(21, -1);
                            c4550h.f53763y = obtainStyledAttributes2.getString(12);
                            c4550h.f53761w = obtainStyledAttributes2.getResourceId(13, 0);
                            c4550h.f53762x = obtainStyledAttributes2.getString(15);
                            String string3 = obtainStyledAttributes2.getString(14);
                            boolean z10 = string3 != null;
                            if (z10 && c4550h.f53761w == 0 && c4550h.f53762x == null) {
                                c4550h.f53764z = (n) c4550h.a(string3, f53766f, this.f53768b);
                            } else {
                                if (z10) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c4550h.f53764z = null;
                            }
                            c4550h.f53737A = obtainStyledAttributes2.getText(17);
                            c4550h.f53738B = obtainStyledAttributes2.getText(22);
                            if (obtainStyledAttributes2.hasValue(19)) {
                                c4550h.f53740D = AbstractC1249q0.c(obtainStyledAttributes2.getInt(19, -1), c4550h.f53740D);
                            } else {
                                c4550h.f53740D = null;
                            }
                            if (obtainStyledAttributes2.hasValue(18)) {
                                if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = F1.b.e(context, resourceId)) == null) {
                                    colorStateList = obtainStyledAttributes2.getColorStateList(18);
                                }
                                c4550h.f53739C = colorStateList;
                            } else {
                                c4550h.f53739C = null;
                            }
                            obtainStyledAttributes2.recycle();
                            c4550h.f53749h = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            c4550h.f53749h = true;
                            SubMenu addSubMenu = c4550h.f53742a.addSubMenu(c4550h.f53743b, c4550h.f53750i, c4550h.f53751j, c4550h.f53752k);
                            c4550h.b(addSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            b(xmlPullParser2, attributeSet, addSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z6 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i10 = 2;
                        z5 = z5;
                        z6 = z6;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z5 = z5;
            }
            eventType = xmlPullParser2.next();
            i10 = 2;
            z5 = z5;
            z6 = z6;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof q.k)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z5 = false;
        try {
            try {
                xmlResourceParser = this.f53769c.getResources().getLayout(i10);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof q.k) {
                    q.k kVar = (q.k) menu;
                    if (!kVar.f54155p) {
                        kVar.w();
                        z5 = true;
                    }
                }
                b(xmlResourceParser, asAttributeSet, menu);
                if (z5) {
                    ((q.k) menu).v();
                }
                xmlResourceParser.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z5) {
                ((q.k) menu).v();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th2;
        }
    }
}
