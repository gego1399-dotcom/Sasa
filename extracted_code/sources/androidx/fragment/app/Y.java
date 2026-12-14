package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import i.InterfaceC3614a;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class Y implements InterfaceC3614a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f21473b;

    public /* synthetic */ Y(k0 k0Var, int i10) {
        this.f21472a = i10;
        this.f21473b = k0Var;
    }

    @Override // i.InterfaceC3614a
    public final void a(Object obj) {
        switch (this.f21472a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
                }
                k0 k0Var = this.f21473b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) k0Var.f21521G.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = fragmentManager$LaunchedFragmentInfo.f21410a;
                    int i11 = fragmentManager$LaunchedFragmentInfo.f21411b;
                    I c2 = k0Var.f21534c.c(str);
                    if (c2 == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    } else {
                        c2.onRequestPermissionsResult(i11, strArr, iArr);
                        break;
                    }
                }
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                k0 k0Var2 = this.f21473b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) k0Var2.f21521G.pollLast();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = fragmentManager$LaunchedFragmentInfo2.f21410a;
                    int i12 = fragmentManager$LaunchedFragmentInfo2.f21411b;
                    I c4 = k0Var2.f21534c.c(str2);
                    if (c4 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        c4.onActivityResult(i12, activityResult.f20206a, activityResult.f20207b);
                        break;
                    }
                }
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                k0 k0Var3 = this.f21473b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) k0Var3.f21521G.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = fragmentManager$LaunchedFragmentInfo3.f21410a;
                    int i13 = fragmentManager$LaunchedFragmentInfo3.f21411b;
                    I c10 = k0Var3.f21534c.c(str3);
                    if (c10 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        c10.onActivityResult(i13, activityResult2.f20206a, activityResult2.f20207b);
                        break;
                    }
                }
        }
    }
}
