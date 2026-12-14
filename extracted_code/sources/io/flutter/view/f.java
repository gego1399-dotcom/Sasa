package io.flutter.view;

import Em.X;
import Hh.t;
import R1.AbstractC0762i0;
import android.R;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import h1.AbstractC3533l;
import io.flutter.embedding.engine.FlutterJNI;
import io.sentry.m1;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class f extends AccessibilityNodeProvider {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f47582y = 0;

    /* renamed from: a, reason: collision with root package name */
    public final View f47583a;

    /* renamed from: b, reason: collision with root package name */
    public final Bd.o f47584b;

    /* renamed from: c, reason: collision with root package name */
    public final AccessibilityManager f47585c;

    /* renamed from: d, reason: collision with root package name */
    public final AccessibilityViewEmbedder f47586d;

    /* renamed from: e, reason: collision with root package name */
    public final io.flutter.plugin.platform.m f47587e;

    /* renamed from: f, reason: collision with root package name */
    public final ContentResolver f47588f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f47589g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f47590h;

    /* renamed from: i, reason: collision with root package name */
    public e f47591i;

    /* renamed from: j, reason: collision with root package name */
    public Integer f47592j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f47593k;

    /* renamed from: l, reason: collision with root package name */
    public int f47594l;
    public String m;
    public e n;

    /* renamed from: o, reason: collision with root package name */
    public e f47595o;

    /* renamed from: p, reason: collision with root package name */
    public e f47596p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f47597q;

    /* renamed from: r, reason: collision with root package name */
    public int f47598r;

    /* renamed from: s, reason: collision with root package name */
    public C3.c f47599s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f47600t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final a f47601v;

    /* renamed from: w, reason: collision with root package name */
    public final b f47602w;

    /* renamed from: x, reason: collision with root package name */
    public final t f47603x;

    public f(View view, Bd.o oVar, AccessibilityManager accessibilityManager, ContentResolver contentResolver, io.flutter.plugin.platform.m mVar) {
        int i10;
        AccessibilityViewEmbedder accessibilityViewEmbedder = new AccessibilityViewEmbedder(view, 65536);
        this.f47589g = new HashMap();
        this.f47590h = new HashMap();
        this.f47594l = 0;
        this.f47597q = new ArrayList();
        this.f47598r = 0;
        this.f47600t = false;
        this.u = false;
        Zg.a aVar = new Zg.a(17, this);
        a aVar2 = new a(this);
        this.f47601v = aVar2;
        t tVar = new t(this, new Handler(), 1);
        this.f47603x = tVar;
        this.f47583a = view;
        this.f47584b = oVar;
        this.f47585c = accessibilityManager;
        this.f47588f = contentResolver;
        this.f47586d = accessibilityViewEmbedder;
        this.f47587e = mVar;
        oVar.f1975d = aVar;
        ((FlutterJNI) oVar.f1974c).setAccessibilityDelegate(aVar);
        aVar2.onAccessibilityStateChanged(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(aVar2);
        b bVar = new b(this, accessibilityManager);
        this.f47602w = bVar;
        bVar.onTouchExplorationStateChanged(accessibilityManager.isTouchExplorationEnabled());
        accessibilityManager.addTouchExplorationStateChangeListener(bVar);
        this.f47594l |= 128;
        tVar.onChange(false, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, tVar);
        if (Build.VERSION.SDK_INT >= 31 && view != null && view.getResources() != null) {
            i10 = view.getResources().getConfiguration().fontWeightAdjustment;
            if (i10 == Integer.MAX_VALUE || i10 < 300) {
                this.f47594l &= -9;
            } else {
                this.f47594l |= 8;
            }
            ((FlutterJNI) oVar.f1974c).setAccessibilityFeatures(this.f47594l);
        }
        mVar.d(this);
    }

    public static String d(ByteBuffer byteBuffer, String[] strArr) {
        int i10 = byteBuffer.getInt();
        if (i10 == -1) {
            return null;
        }
        return strArr[i10];
    }

    public final boolean a(View view, View view2, AccessibilityEvent accessibilityEvent) {
        Integer recordFlutterId;
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f47586d;
        if (!accessibilityViewEmbedder.requestSendAccessibilityEvent(view, view2, accessibilityEvent) || (recordFlutterId = accessibilityViewEmbedder.getRecordFlutterId(view, accessibilityEvent)) == null) {
            return false;
        }
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 8) {
            this.f47593k = recordFlutterId;
            this.n = null;
            return true;
        }
        if (eventType == 128) {
            this.f47596p = null;
            return true;
        }
        if (eventType == 32768) {
            this.f47592j = recordFlutterId;
            this.f47591i = null;
            return true;
        }
        if (eventType != 65536) {
            return true;
        }
        this.f47593k = null;
        this.f47592j = null;
        return true;
    }

    public final d b(int i10) {
        Integer valueOf = Integer.valueOf(i10);
        HashMap hashMap = this.f47590h;
        d dVar = (d) hashMap.get(valueOf);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        dVar2.f47528b = i10;
        dVar2.f47527a = 267386881 + i10;
        hashMap.put(Integer.valueOf(i10), dVar2);
        return dVar2;
    }

    public final e c(int i10) {
        Integer valueOf = Integer.valueOf(i10);
        HashMap hashMap = this.f47589g;
        e eVar = (e) hashMap.get(valueOf);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        eVar2.f47560b = i10;
        hashMap.put(Integer.valueOf(i10), eVar2);
        return eVar2;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
        boolean h6;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        int i12;
        int i13;
        j(true);
        AccessibilityViewEmbedder accessibilityViewEmbedder = this.f47586d;
        if (i10 >= 65536) {
            return accessibilityViewEmbedder.createAccessibilityNodeInfo(i10);
        }
        HashMap hashMap = this.f47589g;
        View view = this.f47583a;
        if (i10 == -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
            view.onInitializeAccessibilityNodeInfo(obtain);
            if (hashMap.containsKey(0)) {
                obtain.addChild(view, 0);
            }
            obtain.setImportantForAccessibility(false);
            return obtain;
        }
        e eVar = (e) hashMap.get(Integer.valueOf(i10));
        if (eVar != null) {
            int i14 = eVar.f47567i;
            io.flutter.plugin.platform.m mVar = this.f47587e;
            if (i14 == -1 || !mVar.G(i14)) {
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(view, i10);
                obtain2.setImportantForAccessibility((eVar.h(12) || (e.b(eVar) == null && eVar.f47562d == 0)) ? false : true);
                obtain2.setViewIdResourceName("");
                String str5 = eVar.f47571o;
                if (str5 != null) {
                    obtain2.setViewIdResourceName(str5);
                }
                obtain2.setPackageName(view.getContext().getPackageName());
                obtain2.setClassName("android.view.View");
                obtain2.setSource(view, i10);
                obtain2.setFocusable(eVar.j());
                e eVar2 = this.n;
                if (eVar2 != null) {
                    obtain2.setFocused(eVar2.f47560b == i10);
                }
                e eVar3 = this.f47591i;
                if (eVar3 != null) {
                    obtain2.setAccessibilityFocused(eVar3.f47560b == i10);
                }
                if (eVar.h(5)) {
                    obtain2.setPassword(eVar.h(11));
                    if (!eVar.h(21)) {
                        obtain2.setClassName("android.widget.EditText");
                    }
                    obtain2.setEditable(!eVar.h(21));
                    int i15 = eVar.f47565g;
                    if (i15 != -1 && (i13 = eVar.f47566h) != -1) {
                        obtain2.setTextSelection(i15, i13);
                    }
                    e eVar4 = this.f47591i;
                    if (eVar4 != null && eVar4.f47560b == i10) {
                        obtain2.setLiveRegion(1);
                    }
                    if (e.a(eVar, c.MOVE_CURSOR_FORWARD_BY_CHARACTER)) {
                        obtain2.addAction(256);
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                    if (e.a(eVar, c.MOVE_CURSOR_BACKWARD_BY_CHARACTER)) {
                        obtain2.addAction(512);
                        i12 = 1;
                    }
                    if (e.a(eVar, c.MOVE_CURSOR_FORWARD_BY_WORD)) {
                        obtain2.addAction(256);
                        i12 |= 2;
                    }
                    if (e.a(eVar, c.MOVE_CURSOR_BACKWARD_BY_WORD)) {
                        obtain2.addAction(512);
                        i12 |= 2;
                    }
                    obtain2.setMovementGranularities(i12);
                    if (eVar.f47563e >= 0) {
                        String str6 = eVar.f47574r;
                        obtain2.setMaxTextLength(((str6 == null ? 0 : str6.length()) - eVar.f47564f) + eVar.f47563e);
                    }
                }
                if (e.a(eVar, c.SET_SELECTION)) {
                    obtain2.addAction(131072);
                }
                if (e.a(eVar, c.COPY)) {
                    obtain2.addAction(16384);
                }
                if (e.a(eVar, c.CUT)) {
                    obtain2.addAction(65536);
                }
                if (e.a(eVar, c.PASTE)) {
                    obtain2.addAction(32768);
                }
                if (e.a(eVar, c.SET_TEXT)) {
                    obtain2.addAction(2097152);
                }
                if (eVar.h(4)) {
                    h6 = true;
                } else {
                    String str7 = eVar.f47532A;
                    h6 = (str7 == null || str7.isEmpty()) ? eVar.h(23) : false;
                }
                if (h6) {
                    obtain2.setClassName("android.widget.Button");
                }
                if (eVar.h(15)) {
                    obtain2.setClassName(m1.IMAGE_VIEW_CLASS_NAME);
                }
                if (e.a(eVar, c.DISMISS)) {
                    obtain2.setDismissable(true);
                    obtain2.addAction(1048576);
                }
                e eVar5 = eVar.f47550S;
                if (eVar5 != null) {
                    obtain2.setParent(view, eVar5.f47560b);
                } else {
                    obtain2.setParent(view);
                }
                int i16 = eVar.f47535D;
                if (i16 != -1) {
                    obtain2.setTraversalAfter(view, i16);
                }
                Rect rect = eVar.c0;
                e eVar6 = eVar.f47550S;
                if (eVar6 != null) {
                    Rect rect2 = eVar6.c0;
                    Rect rect3 = new Rect(rect);
                    rect3.offset(-rect2.left, -rect2.top);
                    obtain2.setBoundsInParent(rect3);
                } else {
                    obtain2.setBoundsInParent(rect);
                }
                Rect rect4 = new Rect(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                rect4.offset(iArr[0], iArr[1]);
                obtain2.setBoundsInScreen(rect4);
                obtain2.setVisibleToUser(true);
                obtain2.setEnabled(!eVar.h(7) || eVar.h(8));
                if (e.a(eVar, c.TAP)) {
                    if (eVar.f47554W != null) {
                        str4 = eVar.f47554W.f47531e;
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, str4));
                        obtain2.setClickable(true);
                    } else {
                        obtain2.addAction(16);
                        obtain2.setClickable(true);
                    }
                } else if (eVar.h(24)) {
                    obtain2.addAction(16);
                    obtain2.setClickable(true);
                }
                if (e.a(eVar, c.LONG_PRESS)) {
                    if (eVar.f47555X != null) {
                        str3 = eVar.f47555X.f47531e;
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, str3));
                        obtain2.setLongClickable(true);
                    } else {
                        obtain2.addAction(32);
                        obtain2.setLongClickable(true);
                    }
                }
                c cVar = c.SCROLL_LEFT;
                boolean a2 = e.a(eVar, cVar);
                c cVar2 = c.SCROLL_DOWN;
                c cVar3 = c.SCROLL_UP;
                c cVar4 = c.SCROLL_RIGHT;
                if (a2 || e.a(eVar, cVar3) || e.a(eVar, cVar4) || e.a(eVar, cVar2)) {
                    obtain2.setScrollable(true);
                    if (eVar.h(19)) {
                        if (e.a(eVar, cVar) || e.a(eVar, cVar4)) {
                            obtain2.setClassName("android.widget.HorizontalScrollView");
                        } else {
                            obtain2.setClassName("android.widget.ScrollView");
                        }
                    }
                }
                if (k(eVar)) {
                    if (e.a(eVar, cVar) || e.a(eVar, cVar4)) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, eVar.f47568j, false));
                        } else {
                            AbstractC3533l.o();
                            obtain2.setCollectionInfo(AbstractC0762i0.f(eVar.f47568j));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(eVar.f47568j, 1, false));
                    } else {
                        AbstractC3533l.o();
                        obtain2.setCollectionInfo(AbstractC0762i0.c(eVar.f47568j));
                    }
                }
                e eVar7 = eVar.f47550S;
                if (eVar7 != null && k(eVar7) && eVar.f47550S.h(19)) {
                    e eVar8 = eVar.f47550S;
                    ArrayList arrayList = eVar8.f47551T;
                    boolean z5 = (e.a(eVar8, cVar) || e.a(eVar8, cVar4)) ? false : true;
                    int indexOf = arrayList.indexOf(eVar);
                    if (z5) {
                        if (Build.VERSION.SDK_INT < 33) {
                            obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(indexOf, 1, 0, 1, eVar.h(10)));
                        } else {
                            AbstractC3533l.y();
                            obtain2.setCollectionItemInfo(AbstractC0762i0.d(indexOf, eVar.h(10)));
                        }
                    } else if (Build.VERSION.SDK_INT < 33) {
                        obtain2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, indexOf, 1, eVar.h(10)));
                    } else {
                        AbstractC3533l.y();
                        obtain2.setCollectionItemInfo(AbstractC0762i0.g(indexOf, eVar.h(10)));
                    }
                }
                if (e.a(eVar, cVar) || e.a(eVar, cVar3)) {
                    obtain2.addAction(4096);
                }
                if (e.a(eVar, cVar4) || e.a(eVar, cVar2)) {
                    obtain2.addAction(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                }
                c cVar5 = c.INCREASE;
                boolean a10 = e.a(eVar, cVar5);
                c cVar6 = c.DECREASE;
                if (a10 || e.a(eVar, cVar6)) {
                    obtain2.setClassName("android.widget.SeekBar");
                    if (e.a(eVar, cVar5)) {
                        obtain2.addAction(4096);
                    }
                    if (e.a(eVar, cVar6)) {
                        obtain2.addAction(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                    }
                }
                if (eVar.h(16)) {
                    obtain2.setLiveRegion(1);
                }
                int i17 = 5;
                if (eVar.h(5)) {
                    C2959j c2959j = new C2959j(i17);
                    c2959j.B(eVar.f47574r);
                    c2959j.z(eVar.f47575s);
                    c2959j.A(eVar.d());
                    obtain2.setText(c2959j.D());
                    if (Build.VERSION.SDK_INT >= 28) {
                        SpannableString e10 = eVar.e();
                        C2959j c2959j2 = new C2959j(5);
                        c2959j2.B(eVar.f47579x);
                        c2959j2.z(eVar.f47580y);
                        c2959j2.A(eVar.d());
                        CharSequence[] charSequenceArr = {e10, c2959j2.D()};
                        int i18 = 0;
                        CharSequence charSequence = null;
                        for (int i19 = 2; i18 < i19; i19 = 2) {
                            CharSequence charSequence2 = charSequenceArr[i18];
                            if (charSequence2 != null && charSequence2.length() > 0) {
                                charSequence = (charSequence == null || charSequence.length() == 0) ? charSequence2 : TextUtils.concat(charSequence, ", ", charSequence2);
                            }
                            i18++;
                        }
                        obtain2.setHintText(charSequence);
                    }
                } else if (!eVar.h(12)) {
                    CharSequence b7 = e.b(eVar);
                    if (Build.VERSION.SDK_INT < 28 && eVar.f47581z != null) {
                        b7 = ((Object) (b7 != null ? b7 : "")) + "\n" + eVar.f47581z;
                    }
                    if (b7 != null) {
                        obtain2.setContentDescription(b7);
                    }
                }
                int i20 = Build.VERSION.SDK_INT;
                if (i20 >= 28 && (str2 = eVar.f47581z) != null) {
                    obtain2.setTooltipText(str2);
                    if (e.b(eVar) == null) {
                        obtain2.setContentDescription(eVar.f47581z);
                    }
                }
                boolean h10 = eVar.h(1);
                boolean h11 = eVar.h(17);
                obtain2.setCheckable(h10 || h11);
                if (h10) {
                    obtain2.setChecked(eVar.h(2));
                    if (eVar.h(9)) {
                        obtain2.setClassName("android.widget.RadioButton");
                    } else {
                        obtain2.setClassName("android.widget.CheckBox");
                    }
                } else if (h11) {
                    obtain2.setChecked(eVar.h(18));
                    obtain2.setClassName("android.widget.Switch");
                }
                obtain2.setSelected(eVar.h(3));
                if (i20 >= 36 && eVar.h(27)) {
                    obtain2.setExpandedState(eVar.h(28) ? 3 : 1);
                    if (e.a(eVar, c.EXPAND)) {
                        obtain2.addAction(262144);
                    }
                    if (e.a(eVar, c.COLLAPSE)) {
                        obtain2.addAction(524288);
                    }
                }
                if (i20 >= 28) {
                    obtain2.setHeading(eVar.f47534C > 0);
                }
                e eVar9 = this.f47591i;
                if (eVar9 == null || eVar9.f47560b != i10) {
                    obtain2.addAction(64);
                } else {
                    obtain2.addAction(128);
                }
                ArrayList arrayList2 = eVar.f47553V;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        d dVar = (d) it.next();
                        i11 = dVar.f47527a;
                        str = dVar.f47530d;
                        obtain2.addAction(new AccessibilityNodeInfo.AccessibilityAction(i11, str));
                    }
                }
                Iterator it2 = eVar.f47551T.iterator();
                while (it2.hasNext()) {
                    e eVar10 = (e) it2.next();
                    if (!eVar10.h(14)) {
                        int i21 = eVar10.f47567i;
                        if (i21 != -1) {
                            View v10 = mVar.v(i21);
                            if (!mVar.G(eVar10.f47567i) && v10 != null) {
                                v10.setImportantForAccessibility(0);
                                obtain2.addChild(v10);
                            }
                        }
                        obtain2.addChild(view, eVar10.f47560b);
                    }
                }
                return obtain2;
            }
            View v11 = mVar.v(eVar.f47567i);
            if (v11 != null) {
                return accessibilityViewEmbedder.getRootNode(v11, eVar.f47560b, eVar.c0);
            }
        }
        return null;
    }

    public final AccessibilityEvent e(int i10, int i11) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i11);
        View view = this.f47583a;
        obtain.setPackageName(view.getContext().getPackageName());
        obtain.setSource(view, i10);
        return obtain;
    }

    public final boolean f(MotionEvent motionEvent, boolean z5) {
        e i10;
        if (this.f47585c.isTouchExplorationEnabled()) {
            HashMap hashMap = this.f47589g;
            if (!hashMap.isEmpty()) {
                e i11 = ((e) hashMap.get(0)).i(new float[]{motionEvent.getX(), motionEvent.getY(), BitmapDescriptorFactory.HUE_RED, 1.0f}, z5);
                if (i11 == null || i11.f47567i == -1) {
                    if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                        float x10 = motionEvent.getX();
                        float y6 = motionEvent.getY();
                        if (!hashMap.isEmpty() && (i10 = ((e) hashMap.get(0)).i(new float[]{x10, y6, BitmapDescriptorFactory.HUE_RED, 1.0f}, z5)) != this.f47596p) {
                            if (i10 != null) {
                                h(i10.f47560b, 128);
                            }
                            e eVar = this.f47596p;
                            if (eVar != null) {
                                h(eVar.f47560b, 256);
                            }
                            this.f47596p = i10;
                        }
                    } else {
                        if (motionEvent.getAction() != 10) {
                            motionEvent.toString();
                            return false;
                        }
                        e eVar2 = this.f47596p;
                        if (eVar2 != null) {
                            h(eVar2.f47560b, 256);
                            this.f47596p = null;
                        }
                    }
                    return true;
                }
                if (!z5) {
                    return this.f47586d.onAccessibilityHoverEvent(i11.f47560b, motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i10) {
        if (i10 == 1) {
            e eVar = this.n;
            if (eVar != null) {
                return createAccessibilityNodeInfo(eVar.f47560b);
            }
            Integer num = this.f47593k;
            if (num != null) {
                return createAccessibilityNodeInfo(num.intValue());
            }
        } else if (i10 != 2) {
            return null;
        }
        e eVar2 = this.f47591i;
        if (eVar2 != null) {
            return createAccessibilityNodeInfo(eVar2.f47560b);
        }
        Integer num2 = this.f47592j;
        if (num2 != null) {
            return createAccessibilityNodeInfo(num2.intValue());
        }
        return null;
    }

    public final boolean g(e eVar, int i10, Bundle bundle, boolean z5) {
        int i11;
        int i12 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z6 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int i13 = eVar.f47565g;
        int i14 = eVar.f47566h;
        if (i14 >= 0 && i13 >= 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 4) {
                        if (i12 == 8 || i12 == 16) {
                            if (z5) {
                                eVar.f47566h = eVar.f47574r.length();
                            } else {
                                eVar.f47566h = 0;
                            }
                        }
                    } else if (z5 && i14 < eVar.f47574r.length()) {
                        Matcher matcher = Pattern.compile("(?!^)(\\n)").matcher(eVar.f47574r.substring(eVar.f47566h));
                        if (matcher.find()) {
                            eVar.f47566h += matcher.start(1);
                        } else {
                            eVar.f47566h = eVar.f47574r.length();
                        }
                    } else if (!z5 && eVar.f47566h > 0) {
                        Matcher matcher2 = Pattern.compile("(?s:.*)(\\n)").matcher(eVar.f47574r.substring(0, eVar.f47566h));
                        if (matcher2.find()) {
                            eVar.f47566h = matcher2.start(1);
                        } else {
                            eVar.f47566h = 0;
                        }
                    }
                } else if (z5 && i14 < eVar.f47574r.length()) {
                    Matcher matcher3 = Pattern.compile("\\p{L}(\\b)").matcher(eVar.f47574r.substring(eVar.f47566h));
                    matcher3.find();
                    if (matcher3.find()) {
                        eVar.f47566h += matcher3.start(1);
                    } else {
                        eVar.f47566h = eVar.f47574r.length();
                    }
                } else if (!z5 && eVar.f47566h > 0) {
                    Matcher matcher4 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(eVar.f47574r.substring(0, eVar.f47566h));
                    if (matcher4.find()) {
                        eVar.f47566h = matcher4.start(1);
                    }
                }
            } else if (z5 && i14 < eVar.f47574r.length()) {
                eVar.f47566h++;
            } else if (!z5 && (i11 = eVar.f47566h) > 0) {
                eVar.f47566h = i11 - 1;
            }
            if (!z6) {
                eVar.f47565g = eVar.f47566h;
            }
        }
        if (i13 != eVar.f47565g || i14 != eVar.f47566h) {
            String str = eVar.f47574r;
            if (str == null) {
                str = "";
            }
            AccessibilityEvent e10 = e(eVar.f47560b, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            e10.getText().add(str);
            e10.setFromIndex(eVar.f47565g);
            e10.setToIndex(eVar.f47566h);
            e10.setItemCount(str.length());
            i(e10);
        }
        Bd.o oVar = this.f47584b;
        if (i12 == 1) {
            if (z5) {
                c cVar = c.MOVE_CURSOR_FORWARD_BY_CHARACTER;
                if (e.a(eVar, cVar)) {
                    oVar.D(i10, cVar, Boolean.valueOf(z6));
                    return true;
                }
            }
            if (!z5) {
                c cVar2 = c.MOVE_CURSOR_BACKWARD_BY_CHARACTER;
                if (e.a(eVar, cVar2)) {
                    oVar.D(i10, cVar2, Boolean.valueOf(z6));
                    return true;
                }
            }
        } else if (i12 == 2) {
            if (z5) {
                c cVar3 = c.MOVE_CURSOR_FORWARD_BY_WORD;
                if (e.a(eVar, cVar3)) {
                    oVar.D(i10, cVar3, Boolean.valueOf(z6));
                    return true;
                }
            }
            if (!z5) {
                c cVar4 = c.MOVE_CURSOR_BACKWARD_BY_WORD;
                if (e.a(eVar, cVar4)) {
                    oVar.D(i10, cVar4, Boolean.valueOf(z6));
                    return true;
                }
            }
        } else if (i12 == 4 || i12 == 8 || i12 == 16) {
            return true;
        }
        return false;
    }

    public final void h(int i10, int i11) {
        if (this.f47585c.isEnabled()) {
            i(e(i10, i11));
        }
    }

    public final void i(AccessibilityEvent accessibilityEvent) {
        if (this.f47585c.isEnabled()) {
            View view = this.f47583a;
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void j(boolean z5) {
        if (this.f47600t == z5) {
            return;
        }
        this.f47600t = z5;
        if (z5) {
            this.f47594l |= 1;
        } else {
            this.f47594l &= -2;
        }
        ((FlutterJNI) this.f47584b.f1974c).setAccessibilityFeatures(this.f47594l);
    }

    public final boolean k(e eVar) {
        if (eVar.f47568j <= 1) {
            return false;
        }
        e eVar2 = this.f47591i;
        Cg.k kVar = new Cg.k(2, eVar);
        e eVar3 = null;
        if (eVar2 != null) {
            e eVar4 = eVar2.f47550S;
            while (true) {
                if (eVar4 == null) {
                    eVar4 = null;
                    break;
                }
                if (kVar.test(eVar4)) {
                    break;
                }
                eVar4 = eVar4.f47550S;
            }
            if (eVar4 != null) {
                return true;
            }
        }
        e eVar5 = this.f47591i;
        Cg.a aVar = new Cg.a(6);
        if (eVar5 != null) {
            e eVar6 = eVar5.f47550S;
            while (true) {
                if (eVar6 == null) {
                    break;
                }
                if (aVar.test(eVar6)) {
                    eVar3 = eVar6;
                    break;
                }
                eVar6 = eVar6.f47550S;
            }
            if (eVar3 != null) {
                return false;
            }
        }
        return true;
    }

    public final void l(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        io.flutter.plugin.platform.m mVar;
        ArrayList arrayList;
        e eVar;
        int i10;
        int i11;
        e eVar2;
        String str;
        float f6;
        float f10;
        View v10;
        Integer num;
        int i12;
        int i13;
        View v11;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            boolean hasRemaining = byteBuffer.hasRemaining();
            mVar = this.f47587e;
            if (!hasRemaining) {
                break;
            }
            e c2 = c(byteBuffer.getInt());
            ArrayList arrayList3 = c2.f47552U;
            f fVar = c2.f47558a;
            c2.f47536E = true;
            c2.f47542K = c2.f47574r;
            c2.f47543L = c2.f47572p;
            c2.f47537F = c2.f47561c;
            c2.f47538G = c2.f47562d;
            c2.f47539H = c2.f47565g;
            c2.f47540I = c2.f47566h;
            c2.f47541J = c2.f47570l;
            c2.f47561c = byteBuffer.getLong();
            c2.f47562d = byteBuffer.getInt();
            c2.f47563e = byteBuffer.getInt();
            c2.f47564f = byteBuffer.getInt();
            c2.f47565g = byteBuffer.getInt();
            c2.f47566h = byteBuffer.getInt();
            c2.f47567i = byteBuffer.getInt();
            c2.f47568j = byteBuffer.getInt();
            c2.f47569k = byteBuffer.getInt();
            byteBuffer.getInt();
            c2.f47570l = byteBuffer.getFloat();
            c2.m = byteBuffer.getFloat();
            c2.n = byteBuffer.getFloat();
            c2.f47571o = d(byteBuffer, strArr);
            c2.f47572p = d(byteBuffer, strArr);
            c2.f47573q = e.g(byteBuffer, byteBufferArr);
            c2.f47574r = d(byteBuffer, strArr);
            c2.f47575s = e.g(byteBuffer, byteBufferArr);
            c2.f47576t = d(byteBuffer, strArr);
            c2.u = e.g(byteBuffer, byteBufferArr);
            c2.f47577v = d(byteBuffer, strArr);
            c2.f47578w = e.g(byteBuffer, byteBufferArr);
            c2.f47579x = d(byteBuffer, strArr);
            c2.f47580y = e.g(byteBuffer, byteBufferArr);
            c2.f47581z = d(byteBuffer, strArr);
            c2.f47532A = d(byteBuffer, strArr);
            c2.f47533B = d(byteBuffer, strArr);
            c2.f47534C = byteBuffer.getInt();
            byteBuffer.getInt();
            c2.f47544M = byteBuffer.getFloat();
            c2.f47545N = byteBuffer.getFloat();
            c2.f47546O = byteBuffer.getFloat();
            c2.f47547P = byteBuffer.getFloat();
            float[] fArr = c2.f47548Q;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i14 = 0; i14 < 16; i14++) {
                fArr[i14] = byteBuffer.getFloat();
            }
            c2.f47548Q = fArr;
            float[] fArr2 = c2.f47549R;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i15 = 0; i15 < 16; i15++) {
                fArr2[i15] = byteBuffer.getFloat();
            }
            c2.f47549R = fArr2;
            c2.f47556Y = true;
            c2.f47559a0 = true;
            int i16 = byteBuffer.getInt();
            ArrayList arrayList4 = c2.f47551T;
            arrayList4.clear();
            for (int i17 = 0; i17 < i16; i17++) {
                e c4 = fVar.c(byteBuffer.getInt());
                c4.f47550S = c2;
                arrayList4.add(c4);
            }
            int i18 = byteBuffer.getInt();
            arrayList3.clear();
            for (int i19 = 0; i19 < i18; i19++) {
                e c10 = fVar.c(byteBuffer.getInt());
                c10.f47550S = c2;
                arrayList3.add(c10);
            }
            int i20 = byteBuffer.getInt();
            if (i20 == 0) {
                c2.f47553V = null;
            } else {
                ArrayList arrayList5 = c2.f47553V;
                if (arrayList5 == null) {
                    c2.f47553V = new ArrayList(i20);
                } else {
                    arrayList5.clear();
                }
                for (int i21 = 0; i21 < i20; i21++) {
                    d b7 = fVar.b(byteBuffer.getInt());
                    i12 = b7.f47529c;
                    if (i12 == 1) {
                        c2.f47554W = b7;
                    } else {
                        i13 = b7.f47529c;
                        if (i13 == 2) {
                            c2.f47555X = b7;
                        } else {
                            c2.f47553V.add(b7);
                        }
                    }
                    c2.f47553V.add(b7);
                }
            }
            if (!c2.h(14)) {
                if (c2.h(6)) {
                    this.n = c2;
                }
                if (c2.f47536E) {
                    arrayList2.add(c2);
                }
                int i22 = c2.f47567i;
                if (i22 != -1 && !mVar.G(i22) && (v11 = mVar.v(c2.f47567i)) != null) {
                    v11.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap hashMap = this.f47589g;
        e eVar3 = (e) hashMap.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (eVar3 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            eVar3.l(fArr3, hashSet, false);
            eVar3.c(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        e eVar4 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f47597q;
            if (!hasNext) {
                break;
            }
            e eVar5 = (e) it.next();
            if (!arrayList.contains(Integer.valueOf(eVar5.f47560b))) {
                eVar4 = eVar5;
            }
        }
        if (eVar4 == null && !arrayList6.isEmpty()) {
            eVar4 = (e) j0.f.d(1, arrayList6);
        }
        if (eVar4 != null && (eVar4.f47560b != this.f47598r || arrayList6.size() != arrayList.size())) {
            this.f47598r = eVar4.f47560b;
            CharSequence f11 = eVar4.f();
            if (f11 == null) {
                f11 = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.f47583a.setAccessibilityPaneTitle(f11);
            } else {
                AccessibilityEvent e10 = e(eVar4.f47560b, 32);
                e10.getText().add(f11);
                i(e10);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((e) it2.next()).f47560b));
        }
        Iterator it3 = hashMap.entrySet().iterator();
        while (it3.hasNext()) {
            e eVar6 = (e) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(eVar6)) {
                eVar6.f47550S = null;
                if (eVar6.f47567i != -1 && (num = this.f47592j) != null && this.f47586d.platformViewOfNode(num.intValue()) == mVar.v(eVar6.f47567i)) {
                    h(this.f47592j.intValue(), 65536);
                    this.f47592j = null;
                }
                int i23 = eVar6.f47567i;
                if (i23 != -1 && (v10 = mVar.v(i23)) != null) {
                    v10.setImportantForAccessibility(4);
                }
                e eVar7 = this.f47591i;
                if (eVar7 == eVar6) {
                    h(eVar7.f47560b, 65536);
                    this.f47591i = null;
                }
                if (this.n == eVar6) {
                    this.n = null;
                }
                if (this.f47596p == eVar6) {
                    this.f47596p = null;
                }
                it3.remove();
            }
        }
        int i24 = 2048;
        int i25 = 0;
        AccessibilityEvent e11 = e(0, 2048);
        e11.setContentChangeTypes(1);
        i(e11);
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            e eVar8 = (e) it4.next();
            if (!Float.isNaN(eVar8.f47570l) && !Float.isNaN(eVar8.f47541J) && eVar8.f47541J != eVar8.f47570l) {
                AccessibilityEvent e12 = e(eVar8.f47560b, 4096);
                float f12 = eVar8.f47570l;
                float f13 = eVar8.m;
                if (Float.isInfinite(f13)) {
                    if (f12 > 70000.0f) {
                        f12 = 70000.0f;
                    }
                    f13 = 100000.0f;
                }
                if (Float.isInfinite(eVar8.n)) {
                    f6 = f13 + 100000.0f;
                    if (f12 < -70000.0f) {
                        f12 = -70000.0f;
                    }
                    f10 = f12 + 100000.0f;
                } else {
                    float f14 = eVar8.n;
                    f6 = f13 - f14;
                    f10 = f12 - f14;
                }
                int i26 = eVar8.f47538G;
                if ((i26 & 16) != 0 || (i26 & 32) != 0) {
                    e12.setScrollY((int) f10);
                    e12.setMaxScrollY((int) f6);
                } else if ((i26 & 4) != 0 || (i26 & 8) != 0) {
                    e12.setScrollX((int) f10);
                    e12.setMaxScrollX((int) f6);
                }
                int i27 = eVar8.f47568j;
                if (i27 > 0) {
                    e12.setItemCount(i27);
                    e12.setFromIndex(eVar8.f47569k);
                    Iterator it5 = eVar8.f47552U.iterator();
                    int i28 = i25;
                    while (it5.hasNext()) {
                        if (!((e) it5.next()).h(14)) {
                            i28++;
                        }
                    }
                    e12.setToIndex((eVar8.f47569k + i28) - 1);
                }
                i(e12);
            }
            if (eVar8.h(16) && (((str = eVar8.f47572p) != null || eVar8.f47543L != null) && (str == null || !str.equals(eVar8.f47543L)))) {
                AccessibilityEvent e13 = e(eVar8.f47560b, i24);
                e13.setContentChangeTypes(1);
                i(e13);
            }
            e eVar9 = this.f47591i;
            if (eVar9 != null && eVar9.f47560b == eVar8.f47560b) {
                if ((AbstractC3533l.h(3) & eVar8.f47537F) == 0 && eVar8.h(3)) {
                    AccessibilityEvent e14 = e(eVar8.f47560b, 4);
                    e14.getText().add(eVar8.f47572p);
                    i(e14);
                }
            }
            e eVar10 = this.n;
            if (eVar10 != null && (i10 = eVar10.f47560b) == (i11 = eVar8.f47560b) && ((eVar2 = this.f47595o) == null || eVar2.f47560b != i10)) {
                this.f47595o = eVar10;
                i(e(i11, 8));
            } else if (eVar10 == null) {
                this.f47595o = null;
            }
            e eVar11 = this.n;
            if (eVar11 != null && eVar11.f47560b == eVar8.f47560b && (eVar8.f47537F & AbstractC3533l.h(5)) != 0 && eVar8.h(5) && ((eVar = this.f47591i) == null || eVar.f47560b == this.n.f47560b)) {
                String str2 = eVar8.f47542K;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = eVar8.f47574r;
                String str4 = str3 != null ? str3 : "";
                AccessibilityEvent e15 = e(eVar8.f47560b, 16);
                e15.setBeforeText(str2);
                e15.getText().add(str4);
                int i29 = 0;
                while (i29 < str2.length() && i29 < str4.length() && str2.charAt(i29) == str4.charAt(i29)) {
                    i29++;
                }
                if (i29 < str2.length() || i29 < str4.length()) {
                    e15.setFromIndex(i29);
                    int length = str2.length() - 1;
                    int length2 = str4.length() - 1;
                    while (length >= i29 && length2 >= i29 && str2.charAt(length) == str4.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    e15.setRemovedCount((length - i29) + 1);
                    e15.setAddedCount((length2 - i29) + 1);
                } else {
                    e15 = null;
                }
                if (e15 != null) {
                    i(e15);
                }
                if (eVar8.f47539H != eVar8.f47565g || eVar8.f47540I != eVar8.f47566h) {
                    AccessibilityEvent e16 = e(eVar8.f47560b, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                    e16.getText().add(str4);
                    e16.setFromIndex(eVar8.f47565g);
                    e16.setToIndex(eVar8.f47566h);
                    e16.setItemCount(str4.length());
                    i(e16);
                }
            }
            i24 = 2048;
            i25 = 0;
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i10, int i11, Bundle bundle) {
        int i12;
        if (i10 >= 65536) {
            boolean performAction = this.f47586d.performAction(i10, i11, bundle);
            if (performAction && i11 == 128) {
                this.f47592j = null;
            }
            return performAction;
        }
        Integer valueOf = Integer.valueOf(i10);
        HashMap hashMap = this.f47589g;
        e eVar = (e) hashMap.get(valueOf);
        if (eVar != null) {
            c cVar = c.INCREASE;
            c cVar2 = c.DECREASE;
            Bd.o oVar = this.f47584b;
            switch (i11) {
                case 16:
                    oVar.C(i10, c.TAP);
                    return true;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    oVar.C(i10, c.LONG_PRESS);
                    return true;
                case 64:
                    if (this.f47591i == null) {
                        this.f47583a.invalidate();
                    }
                    this.f47591i = eVar;
                    oVar.C(i10, c.DID_GAIN_ACCESSIBILITY_FOCUS);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", "didGainFocus");
                    hashMap2.put("nodeId", Integer.valueOf(eVar.f47560b));
                    ((X) oVar.f1973b).p(hashMap2, null);
                    h(i10, 32768);
                    if (!e.a(eVar, cVar) && !e.a(eVar, cVar2)) {
                        return true;
                    }
                    h(i10, 4);
                    return true;
                case 128:
                    e eVar2 = this.f47591i;
                    if (eVar2 != null && eVar2.f47560b == i10) {
                        this.f47591i = null;
                    }
                    Integer num = this.f47592j;
                    if (num != null && num.intValue() == i10) {
                        this.f47592j = null;
                    }
                    oVar.C(i10, c.DID_LOSE_ACCESSIBILITY_FOCUS);
                    h(i10, 65536);
                    return true;
                case 256:
                    return g(eVar, i10, bundle, true);
                case 512:
                    return g(eVar, i10, bundle, false);
                case 4096:
                    c cVar3 = c.SCROLL_UP;
                    if (e.a(eVar, cVar3)) {
                        oVar.C(i10, cVar3);
                        return true;
                    }
                    c cVar4 = c.SCROLL_LEFT;
                    if (e.a(eVar, cVar4)) {
                        oVar.C(i10, cVar4);
                        return true;
                    }
                    if (e.a(eVar, cVar)) {
                        eVar.f47574r = eVar.f47576t;
                        eVar.f47575s = eVar.u;
                        h(i10, 4);
                        oVar.C(i10, cVar);
                        return true;
                    }
                    break;
                case JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE /* 8192 */:
                    c cVar5 = c.SCROLL_DOWN;
                    if (e.a(eVar, cVar5)) {
                        oVar.C(i10, cVar5);
                        return true;
                    }
                    c cVar6 = c.SCROLL_RIGHT;
                    if (e.a(eVar, cVar6)) {
                        oVar.C(i10, cVar6);
                        return true;
                    }
                    if (e.a(eVar, cVar2)) {
                        eVar.f47574r = eVar.f47577v;
                        eVar.f47575s = eVar.f47578w;
                        h(i10, 4);
                        oVar.C(i10, cVar2);
                        return true;
                    }
                    break;
                case 16384:
                    oVar.C(i10, c.COPY);
                    return true;
                case 32768:
                    oVar.C(i10, c.PASTE);
                    return true;
                case 65536:
                    oVar.C(i10, c.CUT);
                    return true;
                case 131072:
                    HashMap hashMap3 = new HashMap();
                    if (bundle != null && bundle.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") && bundle.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        hashMap3.put("base", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT")));
                        hashMap3.put("extent", Integer.valueOf(bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT")));
                    } else {
                        hashMap3.put("base", Integer.valueOf(eVar.f47566h));
                        hashMap3.put("extent", Integer.valueOf(eVar.f47566h));
                    }
                    oVar.D(i10, c.SET_SELECTION, hashMap3);
                    e eVar3 = (e) hashMap.get(Integer.valueOf(i10));
                    eVar3.f47565g = ((Integer) hashMap3.get("base")).intValue();
                    eVar3.f47566h = ((Integer) hashMap3.get("extent")).intValue();
                    return true;
                case 262144:
                    oVar.C(i10, c.EXPAND);
                    return true;
                case 524288:
                    oVar.C(i10, c.COLLAPSE);
                    return true;
                case 1048576:
                    oVar.C(i10, c.DISMISS);
                    return true;
                case 2097152:
                    String string = (bundle == null || !bundle.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE")) ? "" : bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    oVar.D(i10, c.SET_TEXT, string);
                    eVar.f47574r = string;
                    eVar.f47575s = null;
                    return true;
                case R.id.accessibilityActionShowOnScreen:
                    oVar.C(i10, c.SHOW_ON_SCREEN);
                    return true;
                default:
                    d dVar = (d) this.f47590h.get(Integer.valueOf(i11 - 267386881));
                    if (dVar != null) {
                        i12 = dVar.f47528b;
                        oVar.D(i10, c.CUSTOM_ACTION, Integer.valueOf(i12));
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
