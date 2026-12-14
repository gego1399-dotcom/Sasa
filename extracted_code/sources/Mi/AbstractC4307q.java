package mi;

import de.C2959j;
import g0.AbstractC3328c;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: mi.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC4307q {
    public static final String a(int i10) {
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return "Activity is missing. This might happen when running a certain function from the background that requires a UI element (e.g. requesting permissions or enabling the location services).";
        }
        if (d7 == 1) {
            return "An unexpected error occurred while trying to acquire the device's position.";
        }
        if (d7 == 2) {
            return "Location services are disabled. To receive location updates the location services should be enabled.";
        }
        if (d7 == 3) {
            return "No location permissions are defined in the manifest. Make sure at least ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION are defined in the manifest.";
        }
        if (d7 == 4) {
            return "User denied permissions to access the device's location.";
        }
        if (d7 == 5) {
            return "Already listening for location updates. If you want to restart listening please cancel other subscriptions first";
        }
        throw new IndexOutOfBoundsException();
    }

    public static final int b(int i10) {
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return 0;
        }
        int i11 = 1;
        if (d7 != 1) {
            i11 = 2;
            if (d7 != 2) {
                if (d7 == 3) {
                    return 3;
                }
                throw new IndexOutOfBoundsException();
            }
        }
        return i11;
    }

    public static final String c(int i10) {
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return "ACTIVITY_MISSING";
        }
        if (d7 == 1) {
            return "ERROR_WHILE_ACQUIRING_POSITION";
        }
        if (d7 == 2) {
            return "LOCATION_SERVICES_DISABLED";
        }
        if (d7 == 3) {
            return "PERMISSION_DEFINITIONS_NOT_FOUND";
        }
        if (d7 == 4) {
            return "PERMISSION_DENIED";
        }
        if (d7 == 5) {
            return "PERMISSION_REQUEST_IN_PROGRESS";
        }
        throw new IndexOutOfBoundsException();
    }

    public static int d(int i10, int i11, byte[] bArr) {
        return (Arrays.hashCode(bArr) + i10) * i11;
    }

    public static String e(int i10, int i11, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String f(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String g(kotlin.jvm.internal.x xVar, Class cls, StringBuilder sb2) {
        sb2.append(xVar.b(cls));
        return sb2.toString();
    }

    public static StringBuilder h(C2959j c2959j, String str) {
        org.mp4parser.support.e.a().getClass();
        org.mp4parser.support.e.b(c2959j);
        return new StringBuilder(str);
    }

    public static /* synthetic */ Set i(String str) {
        HashSet hashSet = new HashSet(1);
        Object obj = new Object[]{str}[0];
        Objects.requireNonNull(obj);
        if (hashSet.add(obj)) {
            return Collections.unmodifiableSet(hashSet);
        }
        throw new IllegalArgumentException(Rh.C.m(obj, "duplicate element: "));
    }

    public static KotlinNothingValueException j(String str) {
        P0.a.c(str);
        return new KotlinNothingValueException();
    }

    public static void k(C2959j c2959j) {
        org.mp4parser.support.e.a().getClass();
        org.mp4parser.support.e.b(c2959j);
    }

    public static void l(String str, String str2, String str3) {
        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a(str, str2, str3))));
    }

    public static void m(C4275a c4275a) {
        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(c4275a)));
    }

    public static /* synthetic */ String n(int i10) {
        switch (i10) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }
}
