package androidx.compose.ui.platform;

import A.D;
import A0.A;
import A0.C0059c;
import A0.C0063g;
import A0.C0075t;
import Aj.k;
import C2.AbstractC0226t;
import D.I;
import Dc.f;
import Fa.b;
import M0.C0582a;
import M0.C0585d;
import M0.C0586e;
import M0.C0592k;
import M0.InterfaceC0591j;
import M0.O;
import M0.u;
import M0.y;
import Q0.J;
import Q0.RunnableC0711q;
import Q0.a0;
import Q0.c0;
import Q0.d0;
import Q0.e0;
import R0.d;
import R1.C0749c;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.B0;
import S0.C0859b0;
import S0.C0866f;
import S0.C0871h0;
import S0.C0887w;
import S0.EnumC0890z;
import S0.F0;
import S0.M;
import S0.Y;
import S0.Z;
import S0.r0;
import S0.s0;
import S0.u0;
import S0.w0;
import S0.z0;
import T0.A0;
import T0.AbstractC0904g0;
import T0.AbstractC0939y0;
import T0.C0894b0;
import T0.C0898d0;
import T0.C0902f0;
import T0.C0903g;
import T0.C0905h;
import T0.C0907i;
import T0.C0908i0;
import T0.C0913l;
import T0.C0914l0;
import T0.C0915m;
import T0.C0918n0;
import T0.C0919o;
import T0.C0921p;
import T0.C0928t;
import T0.C0930u;
import T0.C0932v;
import T0.C0933v0;
import T0.D0;
import T0.E;
import T0.G;
import T0.H;
import T0.I0;
import T0.InterfaceC0916m0;
import T0.K;
import T0.K0;
import T0.N;
import T0.S0;
import T0.U;
import T0.U0;
import T0.V;
import T0.V0;
import T0.ViewTreeObserverOnScrollChangedListenerC0909j;
import T0.ViewTreeObserverOnTouchModeChangeListenerC0911k;
import T0.c1;
import T0.d1;
import T0.e1;
import T0.f1;
import T0.r;
import Y.i;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1104d;
import a1.C1111k;
import a1.InterfaceC1113m;
import a1.s;
import a1.v;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import androidx.recyclerview.widget.LinearLayoutManager;
import b1.C1427a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import de.C2959j;
import h0.F;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.W;
import h1.InterfaceC3528g;
import h1.InterfaceC3529h;
import i1.x;
import i1.z;
import j0.e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mi.AbstractC4307q;
import mi.C4321x0;
import o2.C4479d;
import q1.AbstractC4629a;
import q1.AbstractC4630b;
import q1.C4631c;
import q1.C4636h;
import q1.InterfaceC4633e;
import q1.t;
import r0.n;
import t0.AbstractC4836q;
import t0.C4840u;
import t0.InterfaceC4837r;
import u0.c;
import u0.h;
import vi.C5066c;
import w0.ViewOnDragListenerC5078a;
import y.AbstractC5272o;
import y.C5243A;
import y.C5248F;
import y.C5252J;
import y.C5276t;
import y.P;
import y0.AbstractC5282C;
import y0.C5286d;
import y0.InterfaceC5281B;
import y0.g;
import y0.j;
import y0.l;
import z0.C5365c;

@Metadata(d1 = {"\u0000\u0082\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0003¥\u0002\u0018J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R+\u0010.\u001a\u00020&2\u0006\u0010'\u001a\u00020&8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R*\u0010=\u001a\u0002052\u0006\u00106\u001a\u0002058\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010C\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR \u0010W\u001a\u00020P8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\bQ\u0010R\u0012\u0004\bU\u0010V\u001a\u0004\bS\u0010TR \u0010]\u001a\b\u0012\u0004\u0012\u00020P0X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010c\u001a\u00020^8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010i\u001a\u00020d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010o\u001a\u00020j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\"\u0010w\u001a\u00020p8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001a\u0010}\u001a\u00020x8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001e\u0010\u0083\u0001\u001a\u00020~8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R5\u0010\u0090\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u0004\u0012\u00020\u00100\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0005\b\u008f\u0001\u0010\u001bR\"\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R \u0010\u009c\u0001\u001a\u00030\u0097\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¢\u0001\u001a\u00030\u009d\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R \u0010¨\u0001\u001a\u00030£\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R1\u0010±\u0001\u001a\u00030©\u00018V@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\bª\u0001\u0010«\u0001\u0012\u0005\b°\u0001\u0010V\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R/\u0010·\u0001\u001a\u00020\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\b²\u0001\u0010¤\u0001\u0012\u0005\b¶\u0001\u0010V\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010\u0012R5\u0010½\u0001\u001a\u0004\u0018\u00010\u00182\b\u0010'\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b¸\u0001\u0010)\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\"\u0010Á\u0001\u001a\u0004\u0018\u00010\u00188FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010º\u0001R'\u0010È\u0001\u001a\u00030Â\u00018\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bÃ\u0001\u0010Ä\u0001\u0012\u0005\bÇ\u0001\u0010V\u001a\u0006\bÅ\u0001\u0010Æ\u0001R \u0010Î\u0001\u001a\u00030É\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R'\u0010Õ\u0001\u001a\u00030Ï\u00018\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bÐ\u0001\u0010Ñ\u0001\u0012\u0005\bÔ\u0001\u0010V\u001a\u0006\bÒ\u0001\u0010Ó\u0001R3\u0010Ü\u0001\u001a\u00030Ö\u00012\u0007\u0010'\u001a\u00030Ö\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b×\u0001\u0010)\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R3\u0010ã\u0001\u001a\u00030Ý\u00012\u0007\u0010'\u001a\u00030Ý\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\bÞ\u0001\u0010)\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R \u0010é\u0001\u001a\u00030ä\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R \u0010ï\u0001\u001a\u00030ê\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001R \u0010õ\u0001\u001a\u00030ð\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001R \u0010û\u0001\u001a\u00030ö\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001R\u0017\u0010þ\u0001\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\bü\u0001\u0010ý\u0001R\u0018\u0010\u0082\u0002\u001a\u00030ÿ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R*\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0005\b\u0087\u0002\u0010\u0016R\u001a\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0088\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001a\u0010\u008f\u0002\u001a\u0005\u0018\u00010\u008c\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0093\u0002\u001a\u00030\u0090\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0017\u0010\u0095\u0002\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010´\u0001R\u0018\u0010\u0097\u0002\u001a\u00030©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u00ad\u0001R\u0018\u0010\u009b\u0002\u001a\u00030\u0098\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0018\u0010\u009f\u0002\u001a\u00030\u009c\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002R\u0018\u0010¡\u0002\u001a\u00030©\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b \u0002\u0010\u00ad\u0001R\u0019\u0010¤\u0002\u001a\u0004\u0018\u00010\u00008VX\u0096\u0004¢\u0006\b\u001a\u0006\b¢\u0002\u0010£\u0002¨\u0006¦\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "LS0/u0;", "Ly0/B;", "", "LM0/j;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "LS0/r0;", "", "getImportantForAutofill", "()I", "Lz0/c;", "getEmbeddedViewFocusRect", "()Lz0/c;", "", "intervalMillis", "", "setAccessibilityEventBatchIntervalMillis", "(J)V", "LS0/A0;", "handler", "setUncaughtExceptionHandler", "(LS0/A0;)V", "Lkotlin/Function1;", "LT0/l;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "accessibilityId", "Landroid/view/View;", "findViewByAccessibilityIdTraversal", "(I)Landroid/view/View;", "LS0/M;", "c", "LS0/M;", "getSharedDrawScope", "()LS0/M;", "sharedDrawScope", "Lq1/e;", "<set-?>", "d", "Lh0/b0;", "getDensity", "()Lq1/e;", "setDensity", "(Lq1/e;)V", "density", "Ly0/j;", "g", "Ly0/j;", "getFocusOwner", "()Ly0/j;", "focusOwner", "LAj/k;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "h", "LAj/k;", "getCoroutineContext", "()LAj/k;", "setCoroutineContext", "(LAj/k;)V", "coroutineContext", "Lw0/a;", "i", "Lw0/a;", "getDragAndDropManager", "()Lw0/a;", "dragAndDropManager", "LT0/c1;", "l", "LT0/c1;", "getViewConfiguration", "()LT0/c1;", "viewConfiguration", "LQ0/q;", "m", "LQ0/q;", "getInsetsListener", "()LQ0/q;", "insetsListener", "Landroidx/compose/ui/node/LayoutNode;", "n", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "getRoot$annotations", "()V", "root", "Ly/z;", "o", "Ly/z;", "getLayoutNodes", "()Ly/z;", "layoutNodes", "Lb1/a;", "p", "Lb1/a;", "getRectManager", "()Lb1/a;", "rectManager", "LS0/B0;", "q", "LS0/B0;", "getRootForTest", "()LS0/B0;", "rootForTest", "La1/s;", "r", "La1/s;", "getSemanticsOwner", "()La1/s;", "semanticsOwner", "Lv0/c;", "t", "Lv0/c;", "getContentCaptureManager$ui_release", "()Lv0/c;", "setContentCaptureManager$ui_release", "(Lv0/c;)V", "contentCaptureManager", "LT0/g;", "u", "LT0/g;", "getAccessibilityManager", "()LT0/g;", "accessibilityManager", "LA0/A;", "v", "LA0/A;", "getGraphicsContext", "()LA0/A;", "graphicsContext", "Lu0/i;", "w", "Lu0/i;", "getAutofillTree", "()Lu0/i;", "autofillTree", "Landroid/content/res/Configuration;", "D", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "configurationChangeObserver", "Lu0/c;", "F", "Lu0/c;", "get_autofillManager$ui_release", "()Lu0/c;", "_autofillManager", "LT0/i;", "H", "LT0/i;", "getClipboardManager", "()LT0/i;", "clipboardManager", "LT0/h;", "I", "LT0/h;", "getClipboard", "()LT0/h;", "clipboard", "LS0/w0;", "J", "LS0/w0;", "getSnapshotObserver", "()LS0/w0;", "snapshotObserver", "", "K", "Z", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "getShowLayoutBounds$annotations", "showLayoutBounds", "V", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", "P0", "get_viewTreeOwners", "()LT0/l;", "set_viewTreeOwners", "(LT0/l;)V", "_viewTreeOwners", "Q0", "Lh0/O0;", "getViewTreeOwners", "viewTreeOwners", "Li1/x;", "W0", "Li1/x;", "getTextInputService", "()Li1/x;", "getTextInputService$annotations", "textInputService", "LT0/S0;", "Y0", "LT0/S0;", "getSoftwareKeyboardController", "()LT0/S0;", "softwareKeyboardController", "Lh1/g;", "Z0", "Lh1/g;", "getFontLoader", "()Lh1/g;", "getFontLoader$annotations", "fontLoader", "Lh1/h;", "a1", "getFontFamilyResolver", "()Lh1/h;", "setFontFamilyResolver", "(Lh1/h;)V", "fontFamilyResolver", "Lq1/t;", "c1", "getLayoutDirection", "()Lq1/t;", "setLayoutDirection", "(Lq1/t;)V", "layoutDirection", "LI0/a;", "d1", "LI0/a;", "getHapticFeedBack", "()LI0/a;", "hapticFeedBack", "LR0/d;", "f1", "LR0/d;", "getModifierLocalManager", "()LR0/d;", "modifierLocalManager", "LT0/U0;", "g1", "LT0/U0;", "getTextToolbar", "()LT0/U0;", "textToolbar", "LM0/u;", "v1", "LM0/u;", "getPointerIconService", "()LM0/u;", "pointerIconService", "getView", "()Landroid/view/View;", "view", "LT0/e1;", "getWindowInfo", "()LT0/e1;", "windowInfo", "uncaughtExceptionHandler", "LS0/A0;", "getUncaughtExceptionHandler$ui_release", "()LS0/A0;", "setUncaughtExceptionHandler$ui_release", "Lu0/f;", "getAutofill", "()Lu0/f;", "autofill", "Lu0/h;", "getAutofillManager", "()Lu0/h;", "autofillManager", "LT0/d0;", "getAndroidViewsHandler$ui_release", "()LT0/d0;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "LQ0/a0;", "getPlacementScope", "()LQ0/a0;", "placementScope", "LJ0/b;", "getInputModeManager", "()LJ0/b;", "inputModeManager", "getScrollCaptureInProgress$ui_release", "scrollCaptureInProgress", "getOutOfFrameExecutor", "()Landroidx/compose/ui/platform/AndroidComposeView;", "outOfFrameExecutor", "T0/y0", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AndroidComposeView extends ViewGroup implements u0, InterfaceC5281B, B0, InterfaceC0591j, DefaultLifecycleObserver, r0 {

    /* renamed from: A1, reason: collision with root package name */
    public static b f21014A1;

    /* renamed from: B1, reason: collision with root package name */
    public static Method f21015B1;

    /* renamed from: w1, reason: collision with root package name */
    public static Class f21016w1;

    /* renamed from: x1, reason: collision with root package name */
    public static Method f21017x1;

    /* renamed from: y1, reason: collision with root package name */
    public static Method f21018y1;

    /* renamed from: z1, reason: collision with root package name */
    public static final C5248F f21019z1 = new C5248F();

    /* renamed from: A, reason: collision with root package name */
    public boolean f21020A;

    /* renamed from: B, reason: collision with root package name */
    public final C0592k f21021B;

    /* renamed from: C, reason: collision with root package name */
    public final D0.a f21022C;

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public Function1 configurationChangeObserver;

    /* renamed from: E, reason: collision with root package name */
    public final C2959j f21024E;

    /* renamed from: F, reason: collision with root package name and from kotlin metadata */
    public final c _autofillManager;

    /* renamed from: G, reason: collision with root package name */
    public boolean f21026G;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public final C0907i clipboardManager;

    /* renamed from: I, reason: collision with root package name and from kotlin metadata */
    public final C0905h clipboard;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public final w0 snapshotObserver;

    /* renamed from: K, reason: collision with root package name and from kotlin metadata */
    public boolean showLayoutBounds;

    /* renamed from: L, reason: collision with root package name */
    public C0898d0 f21031L;

    /* renamed from: M, reason: collision with root package name */
    public C4631c f21032M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f21033N;

    /* renamed from: O, reason: collision with root package name */
    public final Z f21034O;

    /* renamed from: O0, reason: collision with root package name */
    public long f21035O0;

    /* renamed from: P, reason: collision with root package name */
    public long f21036P;

    /* renamed from: P0, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC3475b0 _viewTreeOwners;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f21038Q;

    /* renamed from: Q0, reason: collision with root package name */
    public final F f21039Q0;

    /* renamed from: R, reason: collision with root package name */
    public final float[] f21040R;

    /* renamed from: R0, reason: collision with root package name */
    public Function1 f21041R0;

    /* renamed from: S, reason: collision with root package name */
    public final float[] f21042S;

    /* renamed from: S0, reason: collision with root package name */
    public final Qg.a f21043S0;

    /* renamed from: T, reason: collision with root package name */
    public final float[] f21044T;

    /* renamed from: T0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0909j f21045T0;

    /* renamed from: U0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0911k f21046U0;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public long lastMatrixRecalculationAnimationTime;
    public final z V0;

    /* renamed from: W, reason: collision with root package name */
    public boolean f21048W;

    /* renamed from: W0, reason: collision with root package name and from kotlin metadata */
    public final x textInputService;

    /* renamed from: X0, reason: collision with root package name */
    public final AtomicReference f21050X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final C0933v0 f21051Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final C0908i0 f21052Z0;

    /* renamed from: a, reason: collision with root package name */
    public long f21053a;

    /* renamed from: a1, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC3475b0 fontFamilyResolver;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21055b;

    /* renamed from: b1, reason: collision with root package name */
    public int f21056b1;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final M sharedDrawScope;

    /* renamed from: c1, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC3475b0 layoutDirection;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC3475b0 density;

    /* renamed from: d1, reason: collision with root package name */
    public final I0.b f21060d1;

    /* renamed from: e, reason: collision with root package name */
    public final View f21061e;

    /* renamed from: e1, reason: collision with root package name */
    public final J0.c f21062e1;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f21063f;

    /* renamed from: f1, reason: collision with root package name and from kotlin metadata */
    public final d modifierLocalManager;

    /* renamed from: g, reason: collision with root package name */
    public final l f21065g;

    /* renamed from: g1, reason: collision with root package name */
    public final V f21066g1;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public k coroutineContext;

    /* renamed from: h1, reason: collision with root package name */
    public MotionEvent f21068h1;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final ViewOnDragListenerC5078a dragAndDropManager;

    /* renamed from: i1, reason: collision with root package name */
    public long f21070i1;

    /* renamed from: j, reason: collision with root package name */
    public final I0 f21071j;

    /* renamed from: j1, reason: collision with root package name */
    public final i f21072j1;

    /* renamed from: k, reason: collision with root package name */
    public final C0075t f21073k;

    /* renamed from: k1, reason: collision with root package name */
    public final C5248F f21074k1;

    /* renamed from: l, reason: collision with root package name */
    public final C0894b0 f21075l;

    /* renamed from: l1, reason: collision with root package name */
    public float f21076l1;

    /* renamed from: m, reason: from kotlin metadata */
    public final RunnableC0711q insetsListener;

    /* renamed from: m1, reason: collision with root package name */
    public float f21077m1;

    /* renamed from: n, reason: from kotlin metadata */
    public final LayoutNode root;

    /* renamed from: n1, reason: collision with root package name */
    public final f f21078n1;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final y.z layoutNodes;

    /* renamed from: o1, reason: collision with root package name */
    public final A2.b f21080o1;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final C1427a rectManager;
    public boolean p1;

    /* renamed from: q, reason: collision with root package name */
    public final AndroidComposeView f21082q;

    /* renamed from: q1, reason: collision with root package name */
    public final C0928t f21083q1;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final s semanticsOwner;

    /* renamed from: r1, reason: collision with root package name */
    public final InterfaceC0916m0 f21085r1;

    /* renamed from: s, reason: collision with root package name */
    public final E f21086s;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f21087s1;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public v0.c contentCaptureManager;

    /* renamed from: t1, reason: collision with root package name */
    public final C0749c f21089t1;

    /* renamed from: u, reason: from kotlin metadata */
    public final C0903g accessibilityManager;

    /* renamed from: u1, reason: collision with root package name */
    public View f21090u1;

    /* renamed from: v, reason: collision with root package name */
    public final C0063g f21091v;

    /* renamed from: v1, reason: collision with root package name */
    public final C0930u f21092v1;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public final u0.i autofillTree;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f21094x;

    /* renamed from: y, reason: collision with root package name */
    public ArrayList f21095y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f21096z;

    /* JADX WARN: Type inference failed for: r4v23, types: [T0.j] */
    /* JADX WARN: Type inference failed for: r4v24, types: [T0.k] */
    public AndroidComposeView(Context context, k kVar) {
        super(context);
        this.f21053a = 9205357640488583168L;
        int i10 = 1;
        this.f21055b = true;
        this.sharedDrawScope = new M();
        C4636h a2 = AbstractC4629a.a(context);
        W w6 = W.f45774d;
        this.density = androidx.compose.runtime.d.i(a2, w6);
        int i11 = Build.VERSION.SDK_INT;
        int i12 = 0;
        boolean z5 = i11 >= 35;
        this.f21063f = z5;
        C1104d c1104d = new C1104d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c1104d);
        AbstractC0863d0 abstractC0863d0 = new AbstractC0863d0() { // from class: androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1
            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // S0.AbstractC0863d0
            public final AbstractC4836q h() {
                C0914l0 c0914l0 = new C0914l0();
                c0914l0.f15399o = AndroidComposeView.this;
                return c0914l0;
            }

            public final int hashCode() {
                return AndroidComposeView.this.hashCode();
            }

            @Override // S0.AbstractC0863d0
            public final void i(AbstractC4836q abstractC4836q) {
                ((C0914l0) abstractC4836q).f15399o = AndroidComposeView.this;
            }
        };
        this.f21065g = new l(this, this);
        this.coroutineContext = kVar;
        this.dragAndDropManager = new ViewOnDragListenerC5078a();
        this.f21071j = new I0();
        InterfaceC4837r a10 = androidx.compose.ui.input.key.a.a(new C0915m(this, i10));
        InterfaceC4837r a11 = androidx.compose.ui.input.rotary.a.a(C0919o.f15423f);
        this.f21073k = new C0075t();
        this.f21075l = new C0894b0(ViewConfiguration.get(context));
        RunnableC0711q runnableC0711q = new RunnableC0711q();
        this.insetsListener = runnableC0711q;
        LayoutNode layoutNode = new LayoutNode(3);
        layoutNode.h0(e0.f12609b);
        layoutNode.e0(getDensity());
        layoutNode.j0(getViewConfiguration());
        layoutNode.i0(androidx.compose.ui.layout.b.b(runnableC0711q).d(emptySemanticsElement).d(a11).d(a10).d(((l) getFocusOwner()).f57998e).d(getDragAndDropManager().f56906c).d(abstractC0863d0));
        this.root = layoutNode;
        y.z zVar = AbstractC5272o.f57939a;
        this.layoutNodes = new y.z();
        getLayoutNodes();
        this.rectManager = new C1427a();
        this.f21082q = this;
        this.semanticsOwner = new s(getRoot(), c1104d, getLayoutNodes());
        E e10 = new E(this);
        this.f21086s = e10;
        this.contentCaptureManager = new v0.c(this, new I(0, this, N.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 1));
        C0903g c0903g = new C0903g();
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = c0903g;
        this.f21091v = new C0063g(this);
        this.autofillTree = new u0.i();
        this.f21094x = new ArrayList();
        this.f21021B = new C0592k();
        LayoutNode root = getRoot();
        D0.a aVar = new D0.a();
        aVar.f3051b = root;
        aVar.f3052c = new C0586e((androidx.compose.ui.node.a) root.f20938E.f14817d);
        aVar.f3053d = new Fi.N(17, (byte) 0);
        aVar.f3054e = new C0887w();
        this.f21022C = aVar;
        this.configurationChangeObserver = C0919o.f15421d;
        this.f21024E = new C2959j(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw AbstractC4307q.j("Autofill service could not be located.");
        }
        this._autofillManager = new c(new C4479d(18, autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.clipboardManager = new C0907i(context);
        this.clipboard = new C0905h(getClipboardManager());
        this.snapshotObserver = new w0(new C0915m(this, r3));
        this.f21034O = new Z(getRoot());
        long j10 = Integer.MAX_VALUE;
        this.f21036P = (j10 & 4294967295L) | (j10 << 32);
        this.f21038Q = new int[]{0, 0};
        float[] a12 = A0.F.a();
        this.f21040R = a12;
        this.f21042S = A0.F.a();
        this.f21044T = A0.F.a();
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.f21035O0 = 9187343241974906880L;
        this._viewTreeOwners = androidx.compose.runtime.d.j(null);
        this.f21039Q0 = androidx.compose.runtime.d.e(new C0928t(this, r3));
        this.f21043S0 = new Qg.a(i10, this);
        this.f21045T0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: T0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Class cls = AndroidComposeView.f21016w1;
                AndroidComposeView.this.H();
            }
        };
        this.f21046U0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: T0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z6) {
                ((h0.H0) AndroidComposeView.this.f21062e1.f8132a).setValue(new J0.a(z6 ? 1 : 2));
            }
        };
        z zVar2 = new z(getView(), this);
        this.V0 = zVar2;
        N.f15266a.getClass();
        this.textInputService = new x(zVar2);
        this.f21050X0 = new AtomicReference(null);
        this.f21051Y0 = new C0933v0(getTextInputService());
        this.f21052Z0 = new C0908i0(4);
        this.fontFamilyResolver = androidx.compose.runtime.d.i(im.c.l(context), w6);
        this.f21056b1 = i11 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        t tVar = layoutDirection != 0 ? layoutDirection != 1 ? null : t.f54260b : t.f54259a;
        this.layoutDirection = androidx.compose.runtime.d.j(tVar == null ? t.f54259a : tVar);
        this.f21060d1 = new I0.b(this, 0);
        this.f21062e1 = new J0.c(isInTouchMode() ? 1 : 2, new C0915m(this, i12));
        this.modifierLocalManager = new d(this);
        V v10 = new V();
        new Km.f(new D(25, v10));
        V0 v02 = V0.f15322a;
        this.f21066g1 = v10;
        this.f21072j1 = new i(27);
        this.f21074k1 = new C5248F();
        this.f21078n1 = new f(6, this);
        this.f21080o1 = new A2.b(16, this);
        this.f21083q1 = new C0928t(this, i10);
        this.f21085r1 = i11 < 29 ? new io.sentry.internal.debugmeta.b(a12) : new C0918n0();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        T0.M.f15262a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        R1.W.l(this, e10);
        setOnDragListener(getDragAndDropManager());
        getRoot().d(this);
        if (i11 >= 29) {
            H.f15253a.a(this);
        }
        if (z5) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.f21061e = view;
            addView(view, -1);
        }
        this.f21089t1 = i11 >= 31 ? new C0749c() : null;
        this.f21092v1 = new C0930u(this);
    }

    public static final void b(AndroidComposeView androidComposeView, int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int d7;
        E e10 = androidComposeView.f21086s;
        if (Intrinsics.areEqual(str, e10.f15216G)) {
            int d8 = e10.f15214E.d(i10);
            if (d8 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, d8);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, e10.f15217H) || (d7 = e10.f15215F.d(i10)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, d7);
    }

    public static void f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    public static long g(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return (0 << 32) | size;
        }
        if (mode == 0) {
            return (0 << 32) | Integer.MAX_VALUE;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j10 = size;
        return j10 | (j10 << 32);
    }

    @kotlin.c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @kotlin.c
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0913l get_viewTreeOwners() {
        return (C0913l) ((H0) this._viewTreeOwners).getValue();
    }

    public static View h(View view, int i10) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.areEqual(declaredMethod.invoke(view, null), Integer.valueOf(i10))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View h6 = h(viewGroup.getChildAt(i11), i10);
                    if (h6 != null) {
                        return h6;
                    }
                }
            }
        }
        return null;
    }

    public static void k(LayoutNode layoutNode) {
        layoutNode.E();
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            k((LayoutNode) objArr[i11]);
        }
    }

    public static boolean m(MotionEvent motionEvent) {
        boolean z5 = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z5) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                z5 = (Float.floatToRawIntBits(motionEvent.getX(i10)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i10)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !K0.f15260a.a(motionEvent, i10));
                if (z5) {
                    break;
                }
            }
        }
        return z5;
    }

    private void setDensity(InterfaceC4633e interfaceC4633e) {
        ((H0) this.density).setValue(interfaceC4633e);
    }

    private void setFontFamilyResolver(InterfaceC3529h interfaceC3529h) {
        ((H0) this.fontFamilyResolver).setValue(interfaceC3529h);
    }

    private void setLayoutDirection(t tVar) {
        ((H0) this.layoutDirection).setValue(tVar);
    }

    private final void set_viewTreeOwners(C0913l c0913l) {
        ((H0) this._viewTreeOwners).setValue(c0913l);
    }

    public final void A(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        InterfaceC0916m0 interfaceC0916m0 = this.f21085r1;
        float[] fArr = this.f21042S;
        interfaceC0916m0.u(this, fArr);
        AbstractC0939y0.j(fArr, this.f21044T);
        float x10 = motionEvent.getX();
        float y6 = motionEvent.getY();
        long b7 = A0.F.b((Float.floatToRawIntBits(x10) << 32) | (Float.floatToRawIntBits(y6) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (b7 >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (b7 & 4294967295L));
        this.f21035O0 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public final boolean B() {
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void C(LayoutNode layoutNode) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (layoutNode != null) {
            while (layoutNode != null && layoutNode.r() == S0.I.f14657a) {
                if (!this.f21033N) {
                    LayoutNode v10 = layoutNode.v();
                    if (v10 == null) {
                        break;
                    }
                    long j10 = ((androidx.compose.ui.node.a) v10.f20938E.f14817d).f12600d;
                    if (C4631c.f(j10) && C4631c.e(j10)) {
                        break;
                    }
                }
                layoutNode = layoutNode.v();
            }
            if (layoutNode == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long D(long j10) {
        z();
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (this.f21035O0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (this.f21035O0 & 4294967295L));
        return A0.F.b((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), this.f21044T);
    }

    public final int E(MotionEvent motionEvent) {
        Object obj;
        if (this.f21087s1) {
            this.f21087s1 = false;
            int metaState = motionEvent.getMetaState();
            this.f21071j.getClass();
            ((H0) f1.f15376a).setValue(new M0.F(metaState));
        }
        C0592k c0592k = this.f21021B;
        io.sentry.internal.debugmeta.b a2 = c0592k.a(motionEvent, this);
        D0.a aVar = this.f21022C;
        if (a2 == null) {
            if (!aVar.f3050a) {
                ((C5276t) ((Fi.N) aVar.f3053d).f5207b).a();
                ((C0586e) aVar.f3052c).c();
            }
            return 0;
        }
        List list = (List) a2.f49152b;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                obj = list.get(size);
                if (((y) obj).f10046e) {
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        obj = null;
        y yVar = (y) obj;
        if (yVar != null) {
            this.f21053a = yVar.f10045d;
        }
        int m = aVar.m(a2, this, n(motionEvent));
        a2.f49153c = null;
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (m & 1) != 0) {
            return m;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c0592k.f9997c.delete(pointerId);
        c0592k.f9996b.delete(pointerId);
        return m;
    }

    public final void F(MotionEvent motionEvent, int i10, long j10, boolean z5) {
        int actionMasked = motionEvent.getActionMasked();
        int i11 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i11 = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            i11 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i11 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerPropertiesArr[i12] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i13 = 0; i13 < pointerCount; i13++) {
            pointerCoordsArr[i13] = new MotionEvent.PointerCoords();
        }
        int i14 = 0;
        while (i14 < pointerCount) {
            int i15 = ((i11 < 0 || i14 < i11) ? 0 : 1) + i14;
            motionEvent.getPointerProperties(i15, pointerPropertiesArr[i14]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i14];
            motionEvent.getPointerCoords(i15, pointerCoords);
            float f6 = pointerCoords.x;
            long q5 = q((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (q5 >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (q5 & 4294967295L));
            i14++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j10 : motionEvent.getDownTime(), j10, i10, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z5 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        io.sentry.internal.debugmeta.b a2 = this.f21021B.a(obtain, this);
        Intrinsics.checkNotNull(a2);
        this.f21022C.m(a2, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(kotlin.jvm.functions.Function2 r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof T0.C0936x
            if (r0 == 0) goto L13
            r0 = r7
            T0.x r0 = (T0.C0936x) r0
            int r1 = r0.f15491l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15491l = r1
            goto L18
        L13:
            T0.x r0 = new T0.x
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f15489j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f15491l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            kotlin.ResultKt.a(r7)
            goto L4b
        L31:
            kotlin.ResultKt.a(r7)
            T0.m r7 = new T0.m
            r2 = 3
            r7.<init>(r5, r2)
            r0.f15491l = r3
            B.f r2 = new B.f
            r3 = 0
            java.util.concurrent.atomic.AtomicReference r4 = r5.f21050X0
            r2.<init>(r7, r4, r6, r3)
            java.lang.Object r6 = dl.J.k(r2, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            kotlin.g r6 = new kotlin.g
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.G(kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H() {
        /*
            r18 = this;
            r0 = r18
            int[] r1 = r0.f21038Q
            r0.getLocationOnScreen(r1)
            long r2 = r0.f21036P
            r4 = 32
            long r5 = r2 >> r4
            int r5 = (int) r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r2 = (int) r2
            r3 = 0
            r8 = r1[r3]
            r9 = 1
            if (r5 != r8) goto L27
            r10 = r1[r9]
            if (r2 != r10) goto L27
            long r10 = r0.lastMatrixRecalculationAnimationTime
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L44
        L27:
            r1 = r1[r9]
            long r10 = (long) r8
            long r10 = r10 << r4
            long r12 = (long) r1
            long r12 = r12 & r6
            long r10 = r10 | r12
            r0.f21036P = r10
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r1) goto L44
            if (r2 == r1) goto L44
            androidx.compose.ui.node.LayoutNode r1 = r0.getRoot()
            S0.O r1 = r1.f20939F
            S0.b0 r1 = r1.f14690p
            r1.n0()
            r1 = r9
            goto L45
        L44:
            r1 = r3
        L45:
            r0.z()
            android.view.View r2 = r0.f21090u1
            if (r2 != 0) goto L52
            android.view.View r2 = r0.getRootView()
            r0.f21090u1 = r2
        L52:
            b1.a r5 = r0.getRectManager()
            long r10 = r0.f21036P
            long r12 = r0.f21035O0
            long r12 = q1.o.g(r12)
            int r8 = r2.getWidth()
            int r2 = r2.getHeight()
            r5.getClass()
            float[] r14 = r0.f21042S
            int r15 = com.bumptech.glide.d.g(r14)
            b1.b r3 = r5.f22618b
            r15 = r15 & 2
            if (r15 != 0) goto L78
        L75:
            r16 = r6
            goto L7a
        L78:
            r14 = 0
            goto L75
        L7a:
            long r6 = r3.f22629c
            boolean r6 = q1.n.a(r12, r6)
            if (r6 != 0) goto L86
            r3.f22629c = r12
            r6 = r9
            goto L87
        L86:
            r6 = 0
        L87:
            long r12 = r3.f22630d
            boolean r7 = q1.n.a(r10, r12)
            if (r7 != 0) goto L92
            r3.f22630d = r10
            r6 = r9
        L92:
            if (r14 == 0) goto L95
            r6 = r9
        L95:
            long r7 = (long) r8
            long r7 = r7 << r4
            long r10 = (long) r2
            long r10 = r10 & r16
            long r7 = r7 | r10
            long r10 = r3.f22631e
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 == 0) goto La4
            r3.f22631e = r7
            r6 = r9
        La4:
            if (r6 != 0) goto Lad
            boolean r2 = r5.f22621e
            if (r2 == 0) goto Lab
            goto Lad
        Lab:
            r3 = 0
            goto Lae
        Lad:
            r3 = r9
        Lae:
            r5.f22621e = r3
            S0.Z r2 = r0.f21034O
            r2.a(r1)
            b1.a r1 = r0.getRectManager()
            r1.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.H():void");
    }

    public final void I(float f6) {
        if (this.f21063f) {
            if (f6 > BitmapDescriptorFactory.HUE_RED) {
                if (Float.isNaN(this.f21076l1) || f6 > this.f21076l1) {
                    this.f21076l1 = f6;
                    return;
                }
                return;
            }
            if (f6 < BitmapDescriptorFactory.HUE_RED) {
                if (Float.isNaN(this.f21077m1) || f6 < this.f21077m1) {
                    this.f21077m1 = f6;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C1111k x10;
        C1101a c1101a;
        Function1 function1;
        c cVar = this._autofillManager;
        if (cVar != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                int keyAt = sparseArray.keyAt(i10);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                if (autofillValue.isText()) {
                    InterfaceC1113m interfaceC1113m = (InterfaceC1113m) cVar.f55286b.f19677c.b(keyAt);
                    if (interfaceC1113m != null && (x10 = ((LayoutNode) interfaceC1113m).x()) != null && (c1101a = (C1101a) a1.t.d(x10, AbstractC1110j.f19638g)) != null && (function1 = (Function1) c1101a.f19615b) != null) {
                    }
                } else if (autofillValue.isDate()) {
                    Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
                } else if (autofillValue.isList()) {
                    Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
                } else if (autofillValue.isToggle()) {
                    Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
                }
            }
        }
        C2959j c2959j = this.f21024E;
        if (c2959j != null) {
            u0.i iVar = (u0.i) c2959j.f42406e;
            if (iVar.f55296a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int keyAt2 = sparseArray.keyAt(i11);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(keyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (iVar.f55296a.get(Integer.valueOf(keyAt2)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f21086s.n(i10, this.f21053a, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f21086s.n(i10, this.f21053a, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            k(getRoot());
        }
        r(true);
        n.k().m();
        this.f21096z = true;
        C0075t c0075t = this.f21073k;
        C0059c c0059c = c0075t.f319a;
        Canvas canvas2 = c0059c.f286a;
        c0059c.f286a = canvas;
        getRoot().i(c0059c, null);
        c0075t.f319a.f286a = canvas2;
        ArrayList arrayList = this.f21094x;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((D0) ((s0) arrayList.get(i10))).f();
            }
        }
        int i11 = d1.f15373a;
        arrayList.clear();
        this.f21096z = false;
        ArrayList arrayList2 = this.f21095y;
        if (arrayList2 != null) {
            Intrinsics.checkNotNull(arrayList2);
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
        if (this.f21063f) {
            AbstractC0904g0.a(this, this.f21076l1);
            View view = this.f21061e;
            if (view == null) {
                Intrinsics.k("frameRateCategoryView");
                throw null;
            }
            AbstractC0904g0.a(view, this.f21077m1);
            if (!Float.isNaN(this.f21077m1)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.f21076l1 = Float.NaN;
            this.f21077m1 = Float.NaN;
        }
        getRectManager().b();
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C0871h0 c0871h0;
        O0.a aVar;
        int size;
        C0871h0 c0871h02;
        AbstractC4836q abstractC4836q;
        C0871h0 c0871h03;
        if (this.p1) {
            A2.b bVar = this.f21080o1;
            removeCallbacks(bVar);
            if (motionEvent.getActionMasked() == 8) {
                this.p1 = false;
            } else {
                bVar.run();
            }
        }
        if (m(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 8) {
            if (!motionEvent.isFromSource(2)) {
                float x10 = motionEvent.getX();
                float y6 = motionEvent.getY();
                Float.floatToRawIntBits(x10);
                Float.floatToRawIntBits(y6);
                motionEvent.getEventTime();
                motionEvent.getActionMasked();
                j focusOwner = getFocusOwner();
                new C0921p(this, motionEvent, 0);
                l lVar = (l) focusOwner;
                if (lVar.f57997d.f57990e) {
                    System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
                } else {
                    y0.x c2 = g.c(lVar.f57996c);
                    if (c2 != null) {
                        if (!c2.f54998a.n) {
                            P0.a.b("visitAncestors called on an unattached node");
                        }
                        AbstractC4836q abstractC4836q2 = c2.f54998a;
                        LayoutNode g8 = AbstractC0880o.g(c2);
                        while (g8 != null) {
                            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 2097152) != 0) {
                                while (abstractC4836q2 != null) {
                                    if ((abstractC4836q2.f55000c & 2097152) != 0) {
                                        AbstractC4836q abstractC4836q3 = abstractC4836q2;
                                        e eVar = null;
                                        while (abstractC4836q3 != null) {
                                            if ((abstractC4836q3.f55000c & 2097152) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                                int i10 = 0;
                                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                                    if ((abstractC4836q4.f55000c & 2097152) != 0) {
                                                        i10++;
                                                        if (i10 == 1) {
                                                            abstractC4836q3 = abstractC4836q4;
                                                        } else {
                                                            if (eVar == null) {
                                                                eVar = new e(new AbstractC4836q[16]);
                                                            }
                                                            if (abstractC4836q3 != null) {
                                                                eVar.b(abstractC4836q3);
                                                                abstractC4836q3 = null;
                                                            }
                                                            eVar.b(abstractC4836q4);
                                                        }
                                                    }
                                                }
                                                if (i10 == 1) {
                                                }
                                            }
                                            abstractC4836q3 = AbstractC0880o.b(eVar);
                                        }
                                    }
                                    abstractC4836q2 = abstractC4836q2.f55002e;
                                }
                            }
                            g8 = g8.v();
                            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
                        }
                    }
                }
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (j(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f6 = -motionEvent.getAxisValue(26);
        getContext();
        float scaledVerticalScrollFactor = viewConfiguration.getScaledVerticalScrollFactor() * f6;
        getContext();
        O0.b bVar2 = new O0.b(scaledVerticalScrollFactor, viewConfiguration.getScaledHorizontalScrollFactor() * f6, motionEvent.getDeviceId(), motionEvent.getEventTime());
        j focusOwner2 = getFocusOwner();
        C0921p c0921p = new C0921p(this, motionEvent, 1);
        l lVar2 = (l) focusOwner2;
        if (lVar2.f57997d.f57990e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        y0.x c4 = g.c(lVar2.f57996c);
        if (c4 != null) {
            if (!c4.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            AbstractC4836q abstractC4836q5 = c4.f54998a;
            LayoutNode g9 = AbstractC0880o.g(c4);
            loop0: while (true) {
                if (g9 == null) {
                    abstractC4836q = null;
                    break;
                }
                if ((((AbstractC4836q) g9.f20938E.f14820g).f55001d & 16384) != 0) {
                    while (abstractC4836q5 != null) {
                        if ((abstractC4836q5.f55000c & 16384) != 0) {
                            abstractC4836q = abstractC4836q5;
                            e eVar2 = null;
                            while (abstractC4836q != null) {
                                if (abstractC4836q instanceof O0.a) {
                                    break loop0;
                                }
                                if ((abstractC4836q.f55000c & 16384) != 0 && (abstractC4836q instanceof AbstractC0881p)) {
                                    int i11 = 0;
                                    for (AbstractC4836q abstractC4836q6 = ((AbstractC0881p) abstractC4836q).f14868p; abstractC4836q6 != null; abstractC4836q6 = abstractC4836q6.f55003f) {
                                        if ((abstractC4836q6.f55000c & 16384) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                abstractC4836q = abstractC4836q6;
                                            } else {
                                                if (eVar2 == null) {
                                                    eVar2 = new e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC4836q != null) {
                                                    eVar2.b(abstractC4836q);
                                                    abstractC4836q = null;
                                                }
                                                eVar2.b(abstractC4836q6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                abstractC4836q = AbstractC0880o.b(eVar2);
                            }
                        }
                        abstractC4836q5 = abstractC4836q5.f55002e;
                    }
                }
                g9 = g9.v();
                abstractC4836q5 = (g9 == null || (c0871h03 = g9.f20938E) == null) ? null : (F0) c0871h03.f14819f;
            }
            aVar = (O0.a) abstractC4836q;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            O0.a aVar2 = aVar;
            if (!aVar2.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            AbstractC4836q abstractC4836q7 = aVar2.f54998a.f55002e;
            LayoutNode g10 = AbstractC0880o.g(aVar);
            ArrayList arrayList = null;
            while (g10 != null) {
                if ((((AbstractC4836q) g10.f20938E.f14820g).f55001d & 16384) != 0) {
                    while (abstractC4836q7 != null) {
                        if ((abstractC4836q7.f55000c & 16384) != 0) {
                            AbstractC4836q abstractC4836q8 = abstractC4836q7;
                            e eVar3 = null;
                            while (abstractC4836q8 != null) {
                                if (abstractC4836q8 instanceof O0.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC4836q8);
                                } else if ((abstractC4836q8.f55000c & 16384) != 0 && (abstractC4836q8 instanceof AbstractC0881p)) {
                                    int i12 = 0;
                                    for (AbstractC4836q abstractC4836q9 = ((AbstractC0881p) abstractC4836q8).f14868p; abstractC4836q9 != null; abstractC4836q9 = abstractC4836q9.f55003f) {
                                        if ((abstractC4836q9.f55000c & 16384) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                abstractC4836q8 = abstractC4836q9;
                                            } else {
                                                if (eVar3 == null) {
                                                    eVar3 = new e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC4836q8 != null) {
                                                    eVar3.b(abstractC4836q8);
                                                    abstractC4836q8 = null;
                                                }
                                                eVar3.b(abstractC4836q9);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                abstractC4836q8 = AbstractC0880o.b(eVar3);
                            }
                        }
                        abstractC4836q7 = abstractC4836q7.f55002e;
                    }
                }
                g10 = g10.v();
                abstractC4836q7 = (g10 == null || (c0871h02 = g10.f20938E) == null) ? null : (F0) c0871h02.f14819f;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i13 = size - 1;
                    ((O0.a) arrayList.get(size)).getClass();
                    if (i13 < 0) {
                        break;
                    }
                    size = i13;
                }
            }
            AbstractC4836q abstractC4836q10 = aVar2.f54998a;
            e eVar4 = null;
            while (abstractC4836q10 != null) {
                if (abstractC4836q10 instanceof O0.a) {
                } else if ((abstractC4836q10.f55000c & 16384) != 0 && (abstractC4836q10 instanceof AbstractC0881p)) {
                    int i14 = 0;
                    for (AbstractC4836q abstractC4836q11 = ((AbstractC0881p) abstractC4836q10).f14868p; abstractC4836q11 != null; abstractC4836q11 = abstractC4836q11.f55003f) {
                        if ((abstractC4836q11.f55000c & 16384) != 0) {
                            i14++;
                            if (i14 == 1) {
                                abstractC4836q10 = abstractC4836q11;
                            } else {
                                if (eVar4 == null) {
                                    eVar4 = new e(new AbstractC4836q[16]);
                                }
                                if (abstractC4836q10 != null) {
                                    eVar4.b(abstractC4836q10);
                                    abstractC4836q10 = null;
                                }
                                eVar4.b(abstractC4836q11);
                            }
                        }
                    }
                    if (i14 == 1) {
                    }
                }
                abstractC4836q10 = AbstractC0880o.b(eVar4);
            }
            if (!((Boolean) c0921p.invoke()).booleanValue()) {
                AbstractC4836q abstractC4836q12 = aVar2.f54998a;
                e eVar5 = null;
                while (true) {
                    if (abstractC4836q12 != null) {
                        if (abstractC4836q12 instanceof O0.a) {
                            Function1 function1 = ((O0.a) abstractC4836q12).f11001o;
                            if (function1 != null ? ((Boolean) function1.invoke(bVar2)).booleanValue() : false) {
                                break;
                            }
                        } else if ((abstractC4836q12.f55000c & 16384) != 0 && (abstractC4836q12 instanceof AbstractC0881p)) {
                            int i15 = 0;
                            for (AbstractC4836q abstractC4836q13 = ((AbstractC0881p) abstractC4836q12).f14868p; abstractC4836q13 != null; abstractC4836q13 = abstractC4836q13.f55003f) {
                                if ((abstractC4836q13.f55000c & 16384) != 0) {
                                    i15++;
                                    if (i15 == 1) {
                                        abstractC4836q12 = abstractC4836q13;
                                    } else {
                                        if (eVar5 == null) {
                                            eVar5 = new e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC4836q12 != null) {
                                            eVar5.b(abstractC4836q12);
                                            abstractC4836q12 = null;
                                        }
                                        eVar5.b(abstractC4836q13);
                                    }
                                }
                            }
                            if (i15 == 1) {
                            }
                        }
                        abstractC4836q12 = AbstractC0880o.b(eVar5);
                    } else if (arrayList != null) {
                        int size2 = arrayList.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            Function1 function12 = ((O0.a) arrayList.get(i16)).f11001o;
                            if (!(function12 != null ? ((Boolean) function12.invoke(bVar2)).booleanValue() : false)) {
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0152, code lost:
    
        if (o(r24) == false) goto L68;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((l) getFocusOwner()).e(keyEvent, new C0585d(6, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f21071j.getClass();
        ((H0) f1.f15376a).setValue(new M0.F(metaState));
        return ((l) getFocusOwner()).e(keyEvent, y0.i.f57991c) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0871h0 c0871h0;
        if (isFocused()) {
            l lVar = (l) getFocusOwner();
            if (lVar.f57997d.f57990e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                y0.x c2 = g.c(lVar.f57996c);
                if (c2 != null) {
                    if (!c2.f54998a.n) {
                        P0.a.b("visitAncestors called on an unattached node");
                    }
                    AbstractC4836q abstractC4836q = c2.f54998a;
                    LayoutNode g8 = AbstractC0880o.g(c2);
                    while (g8 != null) {
                        if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 131072) != 0) {
                            while (abstractC4836q != null) {
                                if ((abstractC4836q.f55000c & 131072) != 0) {
                                    AbstractC4836q abstractC4836q2 = abstractC4836q;
                                    e eVar = null;
                                    while (abstractC4836q2 != null) {
                                        if ((abstractC4836q2.f55000c & 131072) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                                            int i10 = 0;
                                            for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                                if ((abstractC4836q3.f55000c & 131072) != 0) {
                                                    i10++;
                                                    if (i10 == 1) {
                                                        abstractC4836q2 = abstractC4836q3;
                                                    } else {
                                                        if (eVar == null) {
                                                            eVar = new e(new AbstractC4836q[16]);
                                                        }
                                                        if (abstractC4836q2 != null) {
                                                            eVar.b(abstractC4836q2);
                                                            abstractC4836q2 = null;
                                                        }
                                                        eVar.b(abstractC4836q3);
                                                    }
                                                }
                                            }
                                            if (i10 == 1) {
                                            }
                                        }
                                        abstractC4836q2 = AbstractC0880o.b(eVar);
                                    }
                                }
                                abstractC4836q = abstractC4836q.f55002e;
                            }
                        }
                        g8 = g8.v();
                        abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            G.f15251a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p1) {
            A2.b bVar = this.f21080o1;
            removeCallbacks(bVar);
            MotionEvent motionEvent2 = this.f21068h1;
            Intrinsics.checkNotNull(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.p1 = false;
            } else {
                bVar.run();
            }
        }
        if (!m(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || o(motionEvent))) {
            int j10 = j(motionEvent);
            if ((j10 & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((j10 & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return h(this, accessibilityId);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        C5365c b7;
        if (view == null || this.f21034O.f14741c) {
            return super.focusSearch(view, i10);
        }
        Object obj = A0.f15169f.get();
        Intrinsics.checkNotNull(obj);
        View b8 = ((A0) obj).b(i10, view, this);
        if (view == this) {
            y0.x c2 = g.c(((l) getFocusOwner()).f57996c);
            b7 = c2 != null ? g.d(c2) : null;
            if (b7 == null) {
                b7 = g.b(view, this);
            }
        } else {
            b7 = g.b(view, this);
        }
        C5286d o3 = g.o(i10);
        int i11 = o3 != null ? o3.f57983a : 6;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (((l) getFocusOwner()).f(i11, b7, new r(objectRef)) != null) {
            Object obj2 = objectRef.f50892a;
            if (obj2 != null) {
                if (b8 != null) {
                    if (i11 == 1 || i11 == 2) {
                        return super.focusSearch(view, i10);
                    }
                    if (AbstractC5282C.g(g.d((y0.x) obj2), g.b(b8, this), b7, i11)) {
                    }
                }
                return this;
            }
            if (b8 == null) {
            }
            return b8;
        }
        return view;
    }

    public final C0898d0 getAndroidViewsHandler$ui_release() {
        if (this.f21031L == null) {
            C0898d0 c0898d0 = new C0898d0(getContext());
            this.f21031L = c0898d0;
            addView(c0898d0, -1);
            requestLayout();
        }
        C0898d0 c0898d02 = this.f21031L;
        Intrinsics.checkNotNull(c0898d02);
        return c0898d02;
    }

    @Override // S0.u0
    public u0.f getAutofill() {
        return this.f21024E;
    }

    @Override // S0.u0
    public h getAutofillManager() {
        return this._autofillManager;
    }

    @Override // S0.u0
    public u0.i getAutofillTree() {
        return this.autofillTree;
    }

    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    /* renamed from: getContentCaptureManager$ui_release, reason: from getter */
    public final v0.c getContentCaptureManager() {
        return this.contentCaptureManager;
    }

    @Override // S0.u0
    public k getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // S0.u0
    public InterfaceC4633e getDensity() {
        return (InterfaceC4633e) ((H0) this.density).getValue();
    }

    @Override // y0.InterfaceC5281B
    public C5365c getEmbeddedViewFocusRect() {
        if (isFocused()) {
            y0.x c2 = g.c(((l) getFocusOwner()).f57996c);
            if (c2 != null) {
                return g.d(c2);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return g.b(findFocus, this);
        }
        return null;
    }

    @Override // S0.u0
    public j getFocusOwner() {
        return this.f21065g;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C5365c embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f58660a);
            rect.top = Math.round(embeddedViewFocusRect.f58661b);
            rect.right = Math.round(embeddedViewFocusRect.f58662c);
            rect.bottom = Math.round(embeddedViewFocusRect.f58663d);
            return;
        }
        if (Intrinsics.areEqual(((l) getFocusOwner()).f(6, null, C0919o.f15422e), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET);
        }
    }

    @Override // S0.u0
    public InterfaceC3529h getFontFamilyResolver() {
        return (InterfaceC3529h) ((H0) this.fontFamilyResolver).getValue();
    }

    @Override // S0.u0
    public InterfaceC3528g getFontLoader() {
        return this.f21052Z0;
    }

    @Override // S0.u0
    public A getGraphicsContext() {
        return this.f21091v;
    }

    @Override // S0.u0
    public I0.a getHapticFeedBack() {
        return this.f21060d1;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f21034O.f14740b.C();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // S0.u0
    public J0.b getInputModeManager() {
        return this.f21062e1;
    }

    public final RunnableC0711q getInsetsListener() {
        return this.insetsListener;
    }

    /* renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, S0.u0
    public t getLayoutDirection() {
        return (t) ((H0) this.layoutDirection).getValue();
    }

    public long getMeasureIteration() {
        Z z5 = this.f21034O;
        if (!z5.f14741c) {
            P0.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return z5.f14745g;
    }

    @Override // S0.u0
    public d getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // S0.u0
    public a0 getPlacementScope() {
        c0 c0Var = d0.f12607a;
        return new J(1, this);
    }

    @Override // S0.u0
    public u getPointerIconService() {
        return this.f21092v1;
    }

    @Override // S0.u0
    public C1427a getRectManager() {
        return this.rectManager;
    }

    @Override // S0.u0
    public LayoutNode getRoot() {
        return this.root;
    }

    public B0 getRootForTest() {
        return this.f21082q;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        C0749c c0749c;
        if (Build.VERSION.SDK_INT < 31 || (c0749c = this.f21089t1) == null) {
            return false;
        }
        return ((Boolean) ((H0) ((InterfaceC3475b0) c0749c.f13135b)).getValue()).booleanValue();
    }

    @Override // S0.u0
    public s getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // S0.u0
    public M getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // S0.u0
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? C0902f0.f15375a.a(this) : this.showLayoutBounds;
    }

    @Override // S0.u0
    public w0 getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // S0.u0
    public S0 getSoftwareKeyboardController() {
        return this.f21051Y0;
    }

    @Override // S0.u0
    public x getTextInputService() {
        return this.textInputService;
    }

    @Override // S0.u0
    public U0 getTextToolbar() {
        return this.f21066g1;
    }

    public final S0.A0 getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    public View getView() {
        return this;
    }

    @Override // S0.u0
    public c1 getViewConfiguration() {
        return this.f21075l;
    }

    public final C0913l getViewTreeOwners() {
        return (C0913l) this.f21039Q0.getValue();
    }

    @Override // S0.u0
    public e1 getWindowInfo() {
        return this.f21071j;
    }

    /* renamed from: get_autofillManager$ui_release, reason: from getter */
    public final c get_autofillManager() {
        return this._autofillManager;
    }

    public final void i(LayoutNode layoutNode, boolean z5) {
        this.f21034O.f(layoutNode, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0155 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004e A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:90:0x0034, B:92:0x003e, B:97:0x004e, B:100:0x007d, B:102:0x0081, B:13:0x0093, B:21:0x00a6, B:23:0x00ac, B:103:0x0056, B:109:0x0062, B:112:0x006a), top: B:89:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.j(android.view.MotionEvent):int");
    }

    public final void l(LayoutNode layoutNode) {
        this.f21034O.p(layoutNode, false);
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            l((LayoutNode) objArr[i11]);
        }
    }

    public final boolean n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y6 = motionEvent.getY();
        return BitmapDescriptorFactory.HUE_RED <= x10 && x10 <= ((float) getWidth()) && BitmapDescriptorFactory.HUE_RED <= y6 && y6 <= ((float) getHeight());
    }

    public final boolean o(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f21068h1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.lifecycle.r lifecycle;
        InterfaceC1349x interfaceC1349x;
        super.onAttachedToWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            setShowLayoutBounds(AbstractC0939y0.h());
        }
        this.insetsListener.onViewAttachedToWindow(this);
        if (i10 > 28) {
            if (f21014A1 == null) {
                b bVar = new b(5);
                f21014A1 = bVar;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    try {
                        if (f21016w1 == null) {
                            f21016w1 = Class.forName("android.os.SystemProperties");
                        }
                        if (f21018y1 == null) {
                            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                            Class cls = f21016w1;
                            f21018y1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                        }
                        Method method = f21018y1;
                        if (method != null) {
                            method.invoke(null, bVar);
                        }
                    } catch (Throwable unused) {
                        Unit unit = Unit.INSTANCE;
                    }
                } finally {
                    StrictMode.setVmPolicy(vmPolicy);
                }
            }
            C5248F c5248f = f21019z1;
            synchronized (c5248f) {
                c5248f.g(this);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        ((H0) this.f21071j.f15256a).setValue(Boolean.valueOf(hasWindowFocus()));
        I0 i02 = this.f21071j;
        new C0928t(this, 0);
        i02.getClass();
        this.f21071j.getClass();
        l(getRoot());
        k(getRoot());
        getSnapshotObserver().f14889a.e();
        C2959j c2959j = this.f21024E;
        if (c2959j != null) {
            u0.g gVar = u0.g.f55295a;
            gVar.getClass();
            ((AutofillManager) c2959j.f42404c).registerCallback(gVar);
        }
        InterfaceC1349x c2 = androidx.lifecycle.Z.c(this);
        m4.f q5 = A2.k.q(this);
        C0913l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (c2 != null && q5 != null && (c2 != (interfaceC1349x = viewTreeOwners.f15397a) || q5 != interfaceC1349x))) {
            if (c2 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (q5 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f15397a.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            c2.getLifecycle().a(this);
            C0913l c0913l = new C0913l(c2, q5);
            set_viewTreeOwners(c0913l);
            Function1 function1 = this.f21041R0;
            if (function1 != null) {
                function1.invoke(c0913l);
            }
            this.f21041R0 = null;
        }
        ((H0) this.f21062e1.f8132a).setValue(new J0.a(isInTouchMode() ? 1 : 2));
        C0913l viewTreeOwners2 = getViewTreeOwners();
        androidx.lifecycle.r lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f15397a.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw AbstractC4307q.j("No lifecycle owner exists");
        }
        lifecycle2.a(this);
        lifecycle2.a(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f21043S0);
        getViewTreeObserver().addOnScrollChangedListener(this.f21045T0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f21046U0);
        if (Build.VERSION.SDK_INT >= 31) {
            K.f15259a.b(this);
        }
        c cVar = this._autofillManager;
        if (cVar != null) {
            ((l) getFocusOwner()).f58000g.g(cVar);
            getSemanticsOwner().f19678d.g(cVar);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        C4840u c4840u = (C4840u) this.f21050X0.get();
        U u = (U) (c4840u != null ? c4840u.f55011b : null);
        if (u == null) {
            return this.V0.f46650d;
        }
        C4840u c4840u2 = (C4840u) u.f15321d.get();
        T0.F0 f02 = (T0.F0) (c4840u2 != null ? c4840u2.f55011b : null);
        return f02 != null && (f02.f15250e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(AbstractC4629a.a(getContext()));
        this.f21071j.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f21056b1) {
            this.f21056b1 = i10 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(im.c.l(getContext()));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r15) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        v0.c cVar = this.contentCaptureManager;
        cVar.getClass();
        AbstractC0226t.i(cVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.insetsListener.onViewDetachedFromWindow(this);
        if (this.f21063f) {
            View view = this.f21061e;
            if (view == null) {
                Intrinsics.k("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28) {
            C5248F c5248f = f21019z1;
            synchronized (c5248f) {
                c5248f.j(this);
                Unit unit = Unit.INSTANCE;
            }
        }
        r0.t tVar = getSnapshotObserver().f14889a;
        C4321x0 c4321x0 = tVar.f54490h;
        if (c4321x0 != null) {
            c4321x0.c();
        }
        tVar.a();
        this.f21071j.getClass();
        C0913l viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.r lifecycle = viewTreeOwners != null ? viewTreeOwners.f15397a.getLifecycle() : null;
        if (lifecycle == null) {
            throw AbstractC4307q.j("No lifecycle owner exists");
        }
        lifecycle.c(this.contentCaptureManager);
        lifecycle.c(this);
        C2959j c2959j = this.f21024E;
        if (c2959j != null) {
            u0.g gVar = u0.g.f55295a;
            gVar.getClass();
            ((AutofillManager) c2959j.f42404c).unregisterCallback(gVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f21043S0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f21045T0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f21046U0);
        if (i10 >= 31) {
            K.f15259a.a(this);
        }
        c cVar = this._autofillManager;
        if (cVar != null) {
            getSemanticsOwner().f19678d.j(cVar);
            ((l) getFocusOwner()).f58000g.j(cVar);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z5, int i10, Rect rect) {
        super.onFocusChanged(z5, i10, rect);
        if (z5 || hasFocus()) {
            return;
        }
        y0.y.a(((l) getFocusOwner()).f57996c, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        this.lastMatrixRecalculationAnimationTime = 0L;
        this.f21034O.j(this.f21083q1);
        this.f21032M = null;
        H();
        if (this.f21031L != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        Z z5 = this.f21034O;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                l(getRoot());
            }
            long g8 = g(i10);
            long g9 = g(i11);
            long h6 = AbstractC4630b.h((int) (g8 >>> 32), (int) (g8 & 4294967295L), (int) (g9 >>> 32), (int) (4294967295L & g9));
            C4631c c4631c = this.f21032M;
            if (c4631c == null) {
                this.f21032M = new C4631c(h6);
                this.f21033N = false;
            } else if (!C4631c.b(c4631c.f54243a, h6)) {
                this.f21033N = true;
            }
            z5.q(h6);
            z5.l();
            setMeasuredDimension(getRoot().y(), getRoot().o());
            if (this.f21031L != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().y(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().o(), 1073741824));
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        if (viewStructure != null) {
            c cVar = this._autofillManager;
            if (cVar != null) {
                LayoutNode layoutNode = cVar.f55286b.f19675a;
                AutofillId autofillId = cVar.f55291g;
                String str = cVar.f55289e;
                C1427a c1427a = cVar.f55288d;
                u0.n.a(viewStructure, layoutNode, autofillId, str, c1427a);
                Object[] objArr = P.f57895a;
                C5248F c5248f = new C5248F(2);
                c5248f.g(layoutNode);
                c5248f.g(viewStructure);
                while (c5248f.e()) {
                    Object k10 = c5248f.k(c5248f.f57894b - 1);
                    Intrinsics.b(k10, "null cannot be cast to non-null type android.view.ViewStructure");
                    ViewStructure viewStructure2 = (ViewStructure) k10;
                    Object k11 = c5248f.k(c5248f.f57894b - 1);
                    Intrinsics.b(k11, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
                    List childrenInfo = ((InterfaceC1113m) k11).getChildrenInfo();
                    int size = childrenInfo.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        InterfaceC1113m interfaceC1113m = (InterfaceC1113m) childrenInfo.get(i11);
                        LayoutNode layoutNode2 = (LayoutNode) interfaceC1113m;
                        if (!layoutNode2.f20949P && layoutNode2.J() && layoutNode2.K()) {
                            C1111k x10 = layoutNode2.x();
                            if (x10 != null) {
                                C5252J c5252j = x10.f19655a;
                                if (c5252j.b(AbstractC1110j.f19638g) || c5252j.b(v.f19726q) || c5252j.b(v.f19727r)) {
                                    ViewStructure newChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    u0.n.a(newChild, interfaceC1113m, autofillId, str, c1427a);
                                    c5248f.g(interfaceC1113m);
                                    c5248f.g(newChild);
                                }
                            }
                            c5248f.g(interfaceC1113m);
                            c5248f.g(viewStructure2);
                        }
                    }
                }
            }
            C2959j c2959j = this.f21024E;
            if (c2959j != null) {
                u0.i iVar = (u0.i) c2959j.f42406e;
                LinkedHashMap linkedHashMap = iVar.f55296a;
                LinkedHashMap linkedHashMap2 = iVar.f55296a;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int addChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int intValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        throw new ClassCastException();
                    }
                    ViewStructure newChild2 = viewStructure.newChild(addChildCount);
                    newChild2.setAutofillId((AutofillId) c2959j.f42405d, intValue);
                    newChild2.setId(intValue, ((AndroidComposeView) c2959j.f42403b).getContext().getPackageName(), null, null);
                    newChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        M0.t tVar;
        int toolType = motionEvent.getToolType(i10);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (tVar = ((C0930u) getPointerIconService()).f15460a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i10);
        }
        Context context = getContext();
        return tVar instanceof C0582a ? PointerIcon.getSystemIcon(context, ((C0582a) tVar).f9973b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC1349x interfaceC1349x) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(AbstractC0939y0.h());
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        if (this.f21055b) {
            t tVar = i10 != 0 ? i10 != 1 ? null : t.f54260b : t.f54259a;
            if (tVar == null) {
                tVar = t.f54259a;
            }
            setLayoutDirection(tVar);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C0749c c0749c;
        if (Build.VERSION.SDK_INT < 31 || (c0749c = this.f21089t1) == null) {
            return;
        }
        c0749c.f(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        v0.c cVar = this.contentCaptureManager;
        cVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            AbstractC0226t.c(cVar, longSparseArray);
        } else {
            cVar.f56555a.post(new q9.j(10, cVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z5) {
        boolean h6;
        ((H0) this.f21071j.f15256a).setValue(Boolean.valueOf(z5));
        this.f21087s1 = true;
        super.onWindowFocusChanged(z5);
        if (!z5 || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (h6 = AbstractC0939y0.h())) {
            return;
        }
        setShowLayoutBounds(h6);
        k(getRoot());
    }

    public final void p(float[] fArr) {
        z();
        A0.F.e(fArr, this.f21042S);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.f21035O0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.f21035O0 & 4294967295L));
        C0919o c0919o = N.f15266a;
        float[] fArr2 = this.f21040R;
        A0.F.d(fArr2);
        A0.F.f(fArr2, intBitsToFloat, intBitsToFloat2);
        N.b(fArr, fArr2);
    }

    public final long q(long j10) {
        z();
        long b7 = A0.F.b(j10, this.f21042S);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.f21035O0 >> 32)) + Float.intBitsToFloat((int) (b7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.f21035O0 & 4294967295L)) + Float.intBitsToFloat((int) (b7 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final void r(boolean z5) {
        C0928t c0928t;
        Z z6 = this.f21034O;
        if (z6.f14740b.C() || ((e) z6.f14743e.f18534a).f49737c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z5) {
                try {
                    c0928t = this.f21083q1;
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                c0928t = null;
            }
            if (z6.j(c0928t)) {
                requestLayout();
            }
            z6.a(false);
            if (this.f21020A) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f21020A = false;
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int ordinal = ((l) getFocusOwner()).f57996c.M0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return super.requestFocus(i10, rect);
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C5286d o3 = g.o(i10);
        int i11 = o3 != null ? o3.f57983a : 7;
        return Intrinsics.areEqual(((l) getFocusOwner()).f(i11, rect != null ? A0.M.A(rect) : null, new C0932v(i11, 0)), Boolean.TRUE);
    }

    public final void s(LayoutNode layoutNode, long j10) {
        Z z5 = this.f21034O;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            z5.k(layoutNode, j10);
            if (!z5.f14740b.C()) {
                z5.a(false);
                if (this.f21020A) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f21020A = false;
                }
            }
            getRectManager().b();
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long intervalMillis) {
        this.f21086s.f15230h = intervalMillis;
    }

    public final void setConfigurationChangeObserver(Function1<? super Configuration, Unit> function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setContentCaptureManager$ui_release(v0.c cVar) {
        this.contentCaptureManager = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void setCoroutineContext(k kVar) {
        this.coroutineContext = kVar;
        AbstractC4836q abstractC4836q = (AbstractC4836q) getRoot().f20938E.f14820g;
        if (abstractC4836q instanceof O) {
            ((O) abstractC4836q).M0();
        }
        if (!abstractC4836q.f54998a.n) {
            P0.a.b("visitSubtreeIf called on an unattached node");
        }
        e eVar = new e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a;
        AbstractC4836q abstractC4836q3 = abstractC4836q2.f55003f;
        if (abstractC4836q3 == null) {
            AbstractC0880o.a(eVar, abstractC4836q2);
        } else {
            eVar.b(abstractC4836q3);
        }
        while (true) {
            int i10 = eVar.f49737c;
            if (i10 == 0) {
                return;
            }
            AbstractC4836q abstractC4836q4 = (AbstractC4836q) eVar.n(i10 - 1);
            if ((abstractC4836q4.f55001d & 16) != 0) {
                for (AbstractC4836q abstractC4836q5 = abstractC4836q4; abstractC4836q5 != null; abstractC4836q5 = abstractC4836q5.f55003f) {
                    if ((abstractC4836q5.f55000c & 16) != 0) {
                        AbstractC0881p abstractC0881p = abstractC4836q5;
                        ?? r5 = 0;
                        while (abstractC0881p != 0) {
                            if (abstractC0881p instanceof z0) {
                                z0 z0Var = (z0) abstractC0881p;
                                if (z0Var instanceof O) {
                                    ((O) z0Var).M0();
                                }
                            } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                AbstractC4836q abstractC4836q6 = abstractC0881p.f14868p;
                                int i11 = 0;
                                abstractC0881p = abstractC0881p;
                                r5 = r5;
                                while (abstractC4836q6 != null) {
                                    if ((abstractC4836q6.f55000c & 16) != 0) {
                                        i11++;
                                        r5 = r5;
                                        if (i11 == 1) {
                                            abstractC0881p = abstractC4836q6;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC0881p != 0) {
                                                r5.b(abstractC0881p);
                                                abstractC0881p = 0;
                                            }
                                            r5.b(abstractC4836q6);
                                        }
                                    }
                                    abstractC4836q6 = abstractC4836q6.f55003f;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                }
                                if (i11 == 1) {
                                }
                            }
                            abstractC0881p = AbstractC0880o.b(r5);
                        }
                    }
                }
            }
            AbstractC0880o.a(eVar, abstractC4836q4);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j10) {
        this.lastMatrixRecalculationAnimationTime = j10;
    }

    public final void setOnViewTreeOwnersAvailable(Function1<? super C0913l, Unit> callback) {
        C0913l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f21041R0 = callback;
    }

    @Override // S0.u0
    public void setShowLayoutBounds(boolean z5) {
        this.showLayoutBounds = z5;
    }

    public void setUncaughtExceptionHandler(S0.A0 handler) {
        this.f21034O.getClass();
    }

    public final void setUncaughtExceptionHandler$ui_release(S0.A0 a02) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(s0 s0Var, boolean z5) {
        ArrayList arrayList = this.f21094x;
        if (!z5) {
            if (this.f21096z) {
                return;
            }
            arrayList.remove(s0Var);
            ArrayList arrayList2 = this.f21095y;
            if (arrayList2 != null) {
                arrayList2.remove(s0Var);
                return;
            }
            return;
        }
        if (!this.f21096z) {
            arrayList.add(s0Var);
            return;
        }
        ArrayList arrayList3 = this.f21095y;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f21095y = arrayList3;
        }
        arrayList3.add(s0Var);
    }

    public final void u() {
        if (this.f21026G) {
            r0.t tVar = getSnapshotObserver().f14889a;
            C0866f c0866f = C0866f.f14796p;
            synchronized (tVar.f54489g) {
                try {
                    e eVar = tVar.f54488f;
                    int i10 = eVar.f49737c;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        r0.s sVar = (r0.s) eVar.f49735a[i12];
                        sVar.e(c0866f);
                        if (!sVar.f54476f.j()) {
                            i11++;
                        } else if (i11 > 0) {
                            Object[] objArr = eVar.f49735a;
                            objArr[i12 - i11] = objArr[i12];
                        }
                    }
                    int i13 = i10 - i11;
                    Arrays.fill(eVar.f49735a, i13, i10, (Object) null);
                    eVar.f49737c = i13;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f21026G = false;
        }
        C0898d0 c0898d0 = this.f21031L;
        if (c0898d0 != null) {
            f(c0898d0);
        }
        c cVar = this._autofillManager;
        if (cVar != null) {
            C5243A c5243a = cVar.f55292h;
            if (c5243a.f57834d == 0 && cVar.f55293i) {
                ((AutofillManager) cVar.f55285a.f53358b).commit();
                cVar.f55293i = false;
            }
            if (c5243a.f57834d != 0) {
                cVar.f55293i = true;
            }
        }
        while (this.f21074k1.e() && this.f21074k1.b(0) != null) {
            int i14 = this.f21074k1.f57894b;
            for (int i15 = 0; i15 < i14; i15++) {
                Function0 function0 = (Function0) this.f21074k1.b(i15);
                C5248F c5248f = this.f21074k1;
                if (i15 < 0 || i15 >= c5248f.f57894b) {
                    c5248f.f(i15);
                    throw null;
                }
                Object[] objArr2 = c5248f.f57893a;
                Object obj = objArr2[i15];
                objArr2[i15] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.f21074k1.l(0, i14);
        }
    }

    public final void v(LayoutNode layoutNode) {
        E e10 = this.f21086s;
        e10.f15210A = true;
        if (e10.w()) {
            e10.y(layoutNode);
        }
        v0.c cVar = this.contentCaptureManager;
        cVar.f56561g = true;
        if (cVar.f()) {
            cVar.f56562h.n(Unit.INSTANCE);
        }
    }

    public final void w(LayoutNode layoutNode, boolean z5, boolean z6, boolean z10) {
        LayoutNode v10;
        LayoutNode v11;
        Z z11 = this.f21034O;
        if (!z5) {
            if (z11.p(layoutNode, z6) && z10) {
                C(layoutNode);
                return;
            }
            return;
        }
        C5066c c5066c = z11.f14740b;
        LayoutNode layoutNode2 = layoutNode.f20956g;
        S0.O o3 = layoutNode.f20939F;
        if (layoutNode2 == null) {
            P0.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int ordinal = o3.f14680d.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!o3.f14681e || z6) {
                    o3.f14681e = true;
                    o3.f14690p.u = true;
                    if (layoutNode.f20949P) {
                        return;
                    }
                    if ((Intrinsics.areEqual(layoutNode.L(), Boolean.TRUE) || Z.h(layoutNode)) && ((v10 = layoutNode.v()) == null || !v10.f20939F.f14681e)) {
                        c5066c.r(layoutNode, EnumC0890z.f14901a);
                    } else if ((layoutNode.K() || Z.i(layoutNode)) && ((v11 = layoutNode.v()) == null || !v11.q())) {
                        c5066c.r(layoutNode, EnumC0890z.f14903c);
                    }
                    if (z11.f14742d || !z10) {
                        return;
                    }
                    C(layoutNode);
                    return;
                }
                return;
            }
        }
        z11.f14746h.b(new Y(layoutNode, true, z6));
    }

    public final void x(LayoutNode layoutNode, boolean z5, boolean z6) {
        S0.O o3 = layoutNode.f20939F;
        Z z10 = this.f21034O;
        if (!z5) {
            z10.getClass();
            int ordinal = o3.f14680d.ordinal();
            if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                return;
            }
            if (ordinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            LayoutNode v10 = layoutNode.v();
            boolean z11 = v10 == null || v10.K();
            if (!z6) {
                if (layoutNode.q()) {
                    return;
                }
                if (layoutNode.p() && layoutNode.K() == z11 && layoutNode.K() == o3.f14690p.f14774t) {
                    return;
                }
            }
            C0859b0 c0859b0 = o3.f14690p;
            c0859b0.f14775v = true;
            c0859b0.f14776w = true;
            if (!layoutNode.f20949P && c0859b0.f14774t && z11) {
                if ((v10 == null || !v10.p()) && (v10 == null || !v10.q())) {
                    z10.f14740b.r(layoutNode, EnumC0890z.f14904d);
                }
                if (z10.f14742d) {
                    return;
                }
                C(null);
                return;
            }
            return;
        }
        C5066c c5066c = z10.f14740b;
        int ordinal2 = o3.f14680d.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                return;
            }
            if (ordinal2 != 2) {
                if (ordinal2 == 3) {
                    return;
                }
                if (ordinal2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if ((o3.f14681e || o3.f14682f) && !z6) {
            return;
        }
        o3.f14682f = true;
        o3.f14683g = true;
        C0859b0 c0859b02 = o3.f14690p;
        c0859b02.f14775v = true;
        c0859b02.f14776w = true;
        if (layoutNode.f20949P) {
            return;
        }
        LayoutNode v11 = layoutNode.v();
        if (Intrinsics.areEqual(layoutNode.L(), Boolean.TRUE) && ((v11 == null || !v11.f20939F.f14681e) && (v11 == null || !v11.f20939F.f14682f))) {
            c5066c.r(layoutNode, EnumC0890z.f14902b);
        } else if (layoutNode.K() && ((v11 == null || !v11.p()) && (v11 == null || !v11.q()))) {
            c5066c.r(layoutNode, EnumC0890z.f14904d);
        }
        if (z10.f14742d) {
            return;
        }
        C(null);
    }

    public final void y() {
        E e10 = this.f21086s;
        e10.f15210A = true;
        if (e10.w() && !e10.f15221L) {
            e10.f15221L = true;
            e10.f15234l.post(e10.f15223N);
        }
        v0.c cVar = this.contentCaptureManager;
        cVar.f56561g = true;
        if (!cVar.f() || cVar.n) {
            return;
        }
        cVar.n = true;
        cVar.f56563i.post(cVar.f56567o);
    }

    public final void z() {
        if (this.f21048W) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = currentAnimationTimeMillis;
            InterfaceC0916m0 interfaceC0916m0 = this.f21085r1;
            float[] fArr = this.f21042S;
            interfaceC0916m0.u(this, fArr);
            AbstractC0939y0.j(fArr, this.f21044T);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f21038Q;
            view.getLocationOnScreen(iArr);
            float f6 = iArr[0];
            float f10 = iArr[1];
            view.getLocationInWindow(iArr);
            float f11 = iArr[0];
            float f12 = f10 - iArr[1];
            this.f21035O0 = (Float.floatToRawIntBits(f6 - f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        Intrinsics.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // S0.u0
    public C0903g getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // S0.u0
    public C0905h getClipboard() {
        return this.clipboard;
    }

    @Override // S0.u0
    public C0907i getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // S0.u0
    public ViewOnDragListenerC5078a getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    public y.z getLayoutNodes() {
        return this.layoutNodes;
    }

    @Override // S0.u0
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i10;
        generateDefaultLayoutParams.height = i11;
        Unit unit = Unit.INSTANCE;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
