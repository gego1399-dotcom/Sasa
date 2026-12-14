package Dg;

import B.C0132e;
import Bd.o;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.shakebugs.shake.LogLevel;
import com.shakebugs.shake.Shake;
import com.shakebugs.shake.ShakeInfo;
import com.shakebugs.shake.ShakeReportConfiguration;
import com.shakebugs.shake.ShakeScreen;
import com.shakebugs.shake.actions.ShakeHomeAction;
import com.shakebugs.shake.actions.ShakeHomeChatAction;
import com.shakebugs.shake.actions.ShakeHomeSubmitAction;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.form.ShakeAttachments;
import com.shakebugs.shake.form.ShakeEmail;
import com.shakebugs.shake.form.ShakeForm;
import com.shakebugs.shake.form.ShakeFormComponent;
import com.shakebugs.shake.form.ShakeInspectButton;
import com.shakebugs.shake.form.ShakePicker;
import com.shakebugs.shake.form.ShakePickerItem;
import com.shakebugs.shake.form.ShakeTextInput;
import com.shakebugs.shake.form.ShakeTitle;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.shakebugs.shake.report.ShakeReportData;
import com.shakebugs.shake.theme.ShakeTheme;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDg/e;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "<init>", "()V", "shake_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements Oh.b, io.flutter.plugin.common.d, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public Context f3557a;

    /* renamed from: b, reason: collision with root package name */
    public Eg.b f3558b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f3559c;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(io.flutter.plugin.common.a aVar) {
        t tVar;
        ShakeForm shakeForm = Shake.getReportConfiguration().getShakeForm();
        Intrinsics.c(shakeForm, "getShakeForm(...)");
        Eg.b bVar = this.f3558b;
        if (bVar != null) {
            Context context = bVar.f4282a;
            ArrayList arrayList = new ArrayList();
            for (ShakeFormComponent shakeFormComponent : shakeForm.getComponents()) {
                if (shakeFormComponent instanceof ShakeTitle) {
                    HashMap hashMap = new HashMap();
                    ShakeTitle shakeTitle = (ShakeTitle) shakeFormComponent;
                    hashMap.put("key", shakeTitle.getKey());
                    hashMap.put("type", shakeFormComponent.getType());
                    hashMap.put("label", shakeTitle.getLabelValue());
                    hashMap.put("labelRes", com.bumptech.glide.d.I(context, shakeTitle.getLabel()));
                    hashMap.put("initialValue", shakeTitle.getInitialValue());
                    hashMap.put("required", Boolean.valueOf(shakeTitle.getRequired()));
                    arrayList.add(hashMap);
                }
                if (shakeFormComponent instanceof ShakeTextInput) {
                    HashMap hashMap2 = new HashMap();
                    ShakeTextInput shakeTextInput = (ShakeTextInput) shakeFormComponent;
                    hashMap2.put("key", shakeTextInput.getKey());
                    hashMap2.put("type", shakeFormComponent.getType());
                    hashMap2.put("label", shakeTextInput.getLabelValue());
                    hashMap2.put("labelRes", com.bumptech.glide.d.I(context, shakeTextInput.getLabel()));
                    hashMap2.put("initialValue", shakeTextInput.getInitialValue());
                    hashMap2.put("required", Boolean.valueOf(shakeTextInput.getRequired()));
                    arrayList.add(hashMap2);
                }
                if (shakeFormComponent instanceof ShakeEmail) {
                    HashMap hashMap3 = new HashMap();
                    ShakeEmail shakeEmail = (ShakeEmail) shakeFormComponent;
                    hashMap3.put("key", shakeEmail.getKey());
                    hashMap3.put("type", shakeFormComponent.getType());
                    hashMap3.put("label", shakeEmail.getLabelValue());
                    hashMap3.put("labelRes", com.bumptech.glide.d.I(context, shakeEmail.getLabel()));
                    hashMap3.put("initialValue", shakeEmail.getInitialValue());
                    hashMap3.put("required", Boolean.valueOf(shakeEmail.getRequired()));
                    arrayList.add(hashMap3);
                }
                if (shakeFormComponent instanceof ShakePicker) {
                    ArrayList arrayList2 = new ArrayList();
                    ShakePicker shakePicker = (ShakePicker) shakeFormComponent;
                    for (ShakePickerItem shakePickerItem : shakePicker.getItems()) {
                        HashMap hashMap4 = new HashMap();
                        hashMap4.put("key", shakePickerItem.getKey());
                        hashMap4.put("text", shakePickerItem.getTextValue());
                        hashMap4.put("textRes", com.bumptech.glide.d.I(context, shakePickerItem.getText()));
                        hashMap4.put("icon", com.bumptech.glide.d.o(shakePickerItem.getIconValue()));
                        hashMap4.put("iconRes", com.bumptech.glide.d.I(context, shakePickerItem.getIcon()));
                        hashMap4.put("tag", shakePickerItem.getTag());
                        arrayList2.add(hashMap4);
                    }
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("key", shakePicker.getKey());
                    hashMap5.put("type", shakeFormComponent.getType());
                    hashMap5.put("label", shakePicker.getLabelValue());
                    hashMap5.put("labelRes", com.bumptech.glide.d.I(context, shakePicker.getLabel()));
                    hashMap5.put("items", arrayList2);
                    arrayList.add(hashMap5);
                }
                if (shakeFormComponent instanceof ShakeAttachments) {
                    HashMap hashMap6 = new HashMap();
                    hashMap6.put("type", shakeFormComponent.getType());
                    arrayList.add(hashMap6);
                }
                if (shakeFormComponent instanceof ShakeInspectButton) {
                    HashMap hashMap7 = new HashMap();
                    hashMap7.put("type", shakeFormComponent.getType());
                    arrayList.add(hashMap7);
                }
            }
            HashMap hashMap8 = new HashMap();
            hashMap8.put("components", arrayList);
            tVar = hashMap8;
        } else {
            tVar = t.f50853a;
        }
        aVar.success(tVar);
    }

    public final void b(MethodCall methodCall, io.flutter.plugin.common.a aVar) {
        ShakeScreen g8 = this.f3558b != null ? Eg.b.g((String) methodCall.a("shakeScreen")) : null;
        if (g8 != null) {
            Shake.getReportConfiguration().setDefaultScreen(g8);
        }
        aVar.success(null);
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Intrinsics.d(activityPluginBinding, "activityPluginBinding");
        this.f3557a = activityPluginBinding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "shake");
        this.f3559c = methodChannel;
        methodChannel.b(this);
        Context context = flutterPluginBinding.f47276a;
        this.f3557a = context;
        Intrinsics.checkNotNull(context);
        this.f3558b = new Eg.b(context, 0);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f3557a = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f3557a = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f3559c;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        String str;
        String str2;
        String str3;
        String str4;
        ChatNotification chatNotification;
        ShakeForm shakeForm;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        LogLevel logLevel;
        Iterator it;
        String str11;
        String str12;
        ShakeTheme shakeTheme;
        ShakeReportConfiguration shakeReportConfiguration;
        NetworkRequest networkRequest;
        NotificationEvent notificationEvent;
        Intrinsics.d(call, "call");
        String str13 = call.f47337a;
        if (str13 != null) {
            String str14 = "type";
            String str15 = "iconRes";
            String str16 = "null cannot be cast to non-null type kotlin.String";
            String str17 = "title";
            String str18 = "chat";
            String str19 = "drawable";
            ArrayList<ShakeHomeAction> arrayList = null;
            switch (str13.hashCode()) {
                case -2022212176:
                    if (str13.equals("isSensitiveDataRedactionEnabled")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isSensitiveDataRedactionEnabled()));
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1991167797:
                    if (str13.equals("setDefaultScreen")) {
                        b(call, (io.flutter.plugin.common.a) result);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1953723151:
                    if (str13.equals("setEnableBlackBox")) {
                        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                        Boolean bool = (Boolean) call.a("enabled");
                        if (bool != null) {
                            Shake.getReportConfiguration().setEnableBlackBox(bool.booleanValue());
                        }
                        aVar.success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1792455116:
                    if (str13.equals("getShakeForm")) {
                        a((io.flutter.plugin.common.a) result);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1707703026:
                    if (str13.equals("registerUser")) {
                        Shake.registerUser((String) call.a("userId"));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1672151095:
                    if (str13.equals("setInvokeShakeOnShakeDeviceEvent")) {
                        io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                        Boolean bool2 = (Boolean) call.a("enabled");
                        if (bool2 != null) {
                            Shake.getReportConfiguration().setInvokeShakeOnShakeDeviceEvent(bool2.booleanValue());
                        }
                        aVar2.success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1435972800:
                    if (str13.equals("setEnableActivityHistory")) {
                        io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) result;
                        Boolean bool3 = (Boolean) call.a("enabled");
                        if (bool3 != null) {
                            Shake.getReportConfiguration().setEnableActivityHistory(bool3.booleanValue());
                        }
                        aVar3.success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1256148608:
                    if (str13.equals("showChatNotification")) {
                        io.flutter.plugin.common.a aVar4 = (io.flutter.plugin.common.a) result;
                        HashMap hashMap = (HashMap) call.a("chatNotification");
                        if (hashMap != null) {
                            if (this.f3558b != null) {
                                try {
                                    Object obj = hashMap.get(User.JsonKeys.ID);
                                    str = obj instanceof String ? (String) obj : null;
                                    Object obj2 = hashMap.get("userId");
                                    str2 = obj2 instanceof String ? (String) obj2 : null;
                                    Object obj3 = hashMap.get("title");
                                    str3 = obj3 instanceof String ? (String) obj3 : null;
                                    Object obj4 = hashMap.get("message");
                                    str4 = obj4 instanceof String ? (String) obj4 : null;
                                } catch (Exception unused) {
                                }
                                if (str != null && str2 != null && str3 != null && str4 != null) {
                                    chatNotification = new ChatNotification(str, str2, str3, str4);
                                    Shake.showChatNotification(chatNotification);
                                }
                            }
                            chatNotification = null;
                            Shake.showChatNotification(chatNotification);
                        }
                        aVar4.success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1188235108:
                    if (str13.equals("clearMetadata")) {
                        Shake.clearMetadata();
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1092597692:
                    if (str13.equals("setScreenshotIncluded")) {
                        io.flutter.plugin.common.a aVar5 = (io.flutter.plugin.common.a) result;
                        Boolean bool4 = (Boolean) call.a("enabled");
                        if (bool4 != null) {
                            Shake.getReportConfiguration().setScreenshotIncluded(bool4.booleanValue());
                        }
                        aVar5.success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -1046559743:
                    if (str13.equals("isInvokeShakeOnShakeDeviceEvent")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isInvokeShakeOnShakeDeviceEvent()));
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -884287377:
                    if (str13.equals("updateUserId")) {
                        Shake.updateUserId((String) call.a("userId"));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -704093426:
                    if (str13.equals("getShowIntroMessage")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getShowIntroMessage()));
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -418973940:
                    if (str13.equals("isScreenshotIncluded")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isScreenshotIncluded()));
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -296871446:
                    if (str13.equals("setShakingThreshold")) {
                        Integer num = (Integer) call.a("shakingThreshold");
                        if (num != null) {
                            Shake.getReportConfiguration().setShakingThreshold(num.intValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    ((io.flutter.plugin.common.a) result).notImplemented();
                    break;
                case -243462488:
                    String str20 = str19;
                    if (str13.equals("setShakeForm")) {
                        HashMap hashMap2 = (HashMap) call.a("shakeForm");
                        Eg.b bVar = this.f3558b;
                        if (bVar != null) {
                            Context context = bVar.f4282a;
                            if (hashMap2 != null) {
                                Object obj5 = hashMap2.get("components");
                                List list = obj5 instanceof List ? (List) obj5 : null;
                                if (list == null) {
                                    list = CollectionsKt.emptyList();
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    Map map = (Map) it2.next();
                                    Object obj6 = map.get("type");
                                    Intrinsics.b(obj6, str16);
                                    String str21 = (String) obj6;
                                    Iterator it3 = it2;
                                    if (Intrinsics.areEqual(str17, str21)) {
                                        str8 = str16;
                                        Object obj7 = map.get("key");
                                        str5 = str17;
                                        String str22 = obj7 instanceof String ? (String) obj7 : null;
                                        if (str22 == null) {
                                            str22 = "";
                                        }
                                        Object obj8 = map.get("label");
                                        String str23 = obj8 instanceof String ? (String) obj8 : null;
                                        Object obj9 = map.get("initialValue");
                                        str6 = str20;
                                        String str24 = obj9 instanceof String ? (String) obj9 : null;
                                        if (str24 == null) {
                                            str24 = "";
                                        }
                                        Object obj10 = map.get("required");
                                        str7 = str15;
                                        Boolean bool5 = obj10 instanceof Boolean ? (Boolean) obj10 : null;
                                        ShakeTitle shakeTitle = new ShakeTitle(str22, str23, str24, bool5 != null ? bool5.booleanValue() : false);
                                        Object obj11 = map.get("labelRes");
                                        shakeTitle.setLabel(com.bumptech.glide.d.N(context, obj11 instanceof String ? (String) obj11 : null, "string"));
                                        arrayList2.add(shakeTitle);
                                    } else {
                                        str5 = str17;
                                        str6 = str20;
                                        str7 = str15;
                                        str8 = str16;
                                    }
                                    if (Intrinsics.areEqual(ShakeTextInput.TYPE, str21)) {
                                        Object obj12 = map.get("key");
                                        String str25 = obj12 instanceof String ? (String) obj12 : null;
                                        if (str25 == null) {
                                            str25 = "";
                                        }
                                        Object obj13 = map.get("label");
                                        String str26 = obj13 instanceof String ? (String) obj13 : null;
                                        Object obj14 = map.get("initialValue");
                                        String str27 = obj14 instanceof String ? (String) obj14 : null;
                                        if (str27 == null) {
                                            str27 = "";
                                        }
                                        Object obj15 = map.get("required");
                                        Boolean bool6 = obj15 instanceof Boolean ? (Boolean) obj15 : null;
                                        ShakeTextInput shakeTextInput = new ShakeTextInput(str25, str26, str27, bool6 != null ? bool6.booleanValue() : false);
                                        Object obj16 = map.get("labelRes");
                                        shakeTextInput.setLabel(com.bumptech.glide.d.N(context, obj16 instanceof String ? (String) obj16 : null, "string"));
                                        arrayList2.add(shakeTextInput);
                                    }
                                    if (Intrinsics.areEqual("email", str21)) {
                                        Object obj17 = map.get("key");
                                        String str28 = obj17 instanceof String ? (String) obj17 : null;
                                        if (str28 == null) {
                                            str28 = "";
                                        }
                                        Object obj18 = map.get("label");
                                        String str29 = obj18 instanceof String ? (String) obj18 : null;
                                        Object obj19 = map.get("initialValue");
                                        String str30 = obj19 instanceof String ? (String) obj19 : null;
                                        if (str30 == null) {
                                            str30 = "";
                                        }
                                        Object obj20 = map.get("required");
                                        Boolean bool7 = obj20 instanceof Boolean ? (Boolean) obj20 : null;
                                        ShakeEmail shakeEmail = new ShakeEmail(str28, str29, str30, bool7 != null ? bool7.booleanValue() : false);
                                        Object obj21 = map.get("labelRes");
                                        shakeEmail.setLabel(com.bumptech.glide.d.N(context, obj21 instanceof String ? (String) obj21 : null, "string"));
                                        arrayList2.add(shakeEmail);
                                    }
                                    if (Intrinsics.areEqual(ShakePicker.TYPE, str21)) {
                                        Object obj22 = map.get("items");
                                        List list2 = obj22 instanceof List ? (List) obj22 : null;
                                        if (list2 == null) {
                                            list2 = CollectionsKt.emptyList();
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it4 = list2.iterator();
                                        while (it4.hasNext()) {
                                            Map map2 = (Map) it4.next();
                                            Object obj23 = map2.get("key");
                                            String str31 = obj23 instanceof String ? (String) obj23 : null;
                                            if (str31 == null) {
                                                str31 = "";
                                            }
                                            Object obj24 = map2.get("text");
                                            String str32 = obj24 instanceof String ? (String) obj24 : null;
                                            Object obj25 = map2.get("icon");
                                            String str33 = obj25 instanceof String ? (String) obj25 : null;
                                            Object obj26 = map2.get("tag");
                                            Iterator it5 = it4;
                                            ShakePickerItem shakePickerItem = new ShakePickerItem(str31, str32, com.bumptech.glide.d.m(context, str33), obj26 instanceof String ? (String) obj26 : null);
                                            String str34 = str7;
                                            Object obj27 = map2.get(str34);
                                            String str35 = str6;
                                            shakePickerItem.setIcon(com.bumptech.glide.d.N(context, obj27 instanceof String ? (String) obj27 : null, str35));
                                            Object obj28 = map2.get("textRes");
                                            shakePickerItem.setText(com.bumptech.glide.d.N(context, obj28 instanceof String ? (String) obj28 : null, "string"));
                                            arrayList3.add(shakePickerItem);
                                            str7 = str34;
                                            str6 = str35;
                                            it4 = it5;
                                        }
                                        str9 = str6;
                                        str10 = str7;
                                        Object obj29 = map.get("key");
                                        String str36 = obj29 instanceof String ? (String) obj29 : null;
                                        if (str36 == null) {
                                            str36 = "";
                                        }
                                        Object obj30 = map.get("label");
                                        ShakePicker shakePicker = new ShakePicker(str36, obj30 instanceof String ? (String) obj30 : null, arrayList3);
                                        Object obj31 = map.get("labelRes");
                                        shakePicker.setLabel(com.bumptech.glide.d.N(context, obj31 instanceof String ? (String) obj31 : null, "string"));
                                        arrayList2.add(shakePicker);
                                    } else {
                                        str9 = str6;
                                        str10 = str7;
                                    }
                                    if (Intrinsics.areEqual(ShakeAttachments.TYPE, str21)) {
                                        arrayList2.add(new ShakeAttachments());
                                    }
                                    if (Intrinsics.areEqual(ShakeInspectButton.TYPE, str21)) {
                                        arrayList2.add(new ShakeInspectButton());
                                    }
                                    str20 = str9;
                                    it2 = it3;
                                    str16 = str8;
                                    str17 = str5;
                                    str15 = str10;
                                }
                                shakeForm = new ShakeForm(arrayList2);
                                Shake.getReportConfiguration().setShakeForm(shakeForm);
                                ((io.flutter.plugin.common.a) result).success(null);
                                break;
                            }
                        }
                        shakeForm = null;
                        Shake.getReportConfiguration().setShakeForm(shakeForm);
                        ((io.flutter.plugin.common.a) result).success(null);
                    }
                    break;
                case -211552655:
                    if (str13.equals("setInvokeShakeOnScreenshot")) {
                        Boolean bool8 = (Boolean) call.a("enabled");
                        if (bool8 != null) {
                            Shake.getReportConfiguration().setInvokeShakeOnScreenshot(bool8.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case -159724969:
                    if (str13.equals("getDefaultScreen")) {
                        ShakeScreen defaultScreen = Shake.getReportConfiguration().getDefaultScreen();
                        Intrinsics.c(defaultScreen, "getDefaultScreen(...)");
                        String str37 = "newTicket";
                        if (this.f3558b != null) {
                            int i10 = Eg.a.f4281a[defaultScreen.ordinal()];
                            String str38 = i10 != 1 ? i10 != 2 ? i10 != 3 ? null : str18 : "newTicket" : "home";
                            if (str38 != null) {
                                str37 = str38;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).success(str37);
                        break;
                    }
                    break;
                case -15457091:
                    if (str13.equals("setConsoleLogsEnabled")) {
                        Boolean bool9 = (Boolean) call.a("enabled");
                        if (bool9 != null) {
                            Shake.getReportConfiguration().setConsoleLogsEnabled(bool9.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 107332:
                    if (str13.equals("log")) {
                        String str39 = (String) call.a("level");
                        String str40 = (String) call.a("message");
                        if (this.f3558b != null) {
                            if (str39 != null) {
                                switch (str39.hashCode()) {
                                    case 3237038:
                                        if (str39.equals("info")) {
                                            logLevel = LogLevel.INFO;
                                            break;
                                        }
                                        break;
                                    case 3641990:
                                        if (str39.equals("warn")) {
                                            logLevel = LogLevel.WARN;
                                            break;
                                        }
                                        break;
                                    case 95458899:
                                        if (str39.equals("debug")) {
                                            logLevel = LogLevel.DEBUG;
                                            break;
                                        }
                                        break;
                                    case 96784904:
                                        if (str39.equals(UiComponentContainer.RESULT_ERROR)) {
                                            logLevel = LogLevel.ERROR;
                                            break;
                                        }
                                        break;
                                    case 351107458:
                                        if (str39.equals("verbose")) {
                                            logLevel = LogLevel.VERBOSE;
                                            break;
                                        }
                                        break;
                                }
                            }
                            logLevel = LogLevel.INFO;
                        } else {
                            logLevel = null;
                        }
                        Shake.log(logLevel, str40);
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 3529469:
                    if (str13.equals("show")) {
                        ShakeScreen g8 = this.f3558b != null ? Eg.b.g((String) call.a("shakeScreen")) : null;
                        if (g8 != null) {
                            Shake.show(g8);
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 109757538:
                    if (str13.equals("start")) {
                        String str41 = (String) call.a("apiKey");
                        ShakeInfo shakeInfo = new ShakeInfo();
                        shakeInfo.setPlatform("Flutter");
                        shakeInfo.setVersionCode("1");
                        shakeInfo.setVersionName("17.1.1");
                        AbstractC2083t.K(shakeInfo);
                        Context context2 = this.f3557a;
                        if (context2 instanceof Activity) {
                            AbstractC2083t.M((Activity) context2, str41);
                        } else if (context2 instanceof Application) {
                            Shake.start((Application) context2, str41);
                        }
                        Shake.setNotificationEventsFilter(new Ch.d(3, this));
                        Shake.getReportConfiguration().setShakeOpenListener(new c(this));
                        Shake.getReportConfiguration().setShakeDismissListener(new c(this));
                        Shake.getReportConfiguration().setShakeSubmitListener(new c(this));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 151564717:
                    if (str13.equals("setPushNotificationsToken")) {
                        Shake.setPushNotificationsToken((String) call.a("token"));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 334445916:
                    if (str13.equals("setHomeActions")) {
                        List list3 = (List) call.a("homeActions");
                        Eg.b bVar2 = this.f3558b;
                        if (bVar2 != null) {
                            Context context3 = bVar2.f4282a;
                            if (list3 != null) {
                                ArrayList<ShakeHomeAction> arrayList4 = new ArrayList<>();
                                Iterator it6 = list3.iterator();
                                while (it6.hasNext()) {
                                    HashMap hashMap3 = (HashMap) it6.next();
                                    Object obj32 = hashMap3.get(str14);
                                    String str42 = obj32 instanceof String ? (String) obj32 : arrayList;
                                    if (str42 != 0) {
                                        int hashCode = str42.hashCode();
                                        if (hashCode == -891535336) {
                                            it = it6;
                                            str11 = str14;
                                            str12 = str19;
                                            if (str42.equals("submit")) {
                                                Object obj33 = hashMap3.get("title");
                                                String str43 = obj33 instanceof String ? (String) obj33 : null;
                                                Object obj34 = hashMap3.get("subtitle");
                                                String str44 = obj34 instanceof String ? (String) obj34 : null;
                                                Object obj35 = hashMap3.get("icon");
                                                ShakeHomeSubmitAction shakeHomeSubmitAction = new ShakeHomeSubmitAction(str43, str44, com.bumptech.glide.d.m(context3, obj35 instanceof String ? (String) obj35 : null));
                                                Object obj36 = hashMap3.get("titleRes");
                                                shakeHomeSubmitAction.setTitle(com.bumptech.glide.d.N(context3, obj36 instanceof String ? (String) obj36 : null, "string"));
                                                Object obj37 = hashMap3.get("subtitleRes");
                                                shakeHomeSubmitAction.setSubtitle(com.bumptech.glide.d.N(context3, obj37 instanceof String ? (String) obj37 : null, "string"));
                                                Object obj38 = hashMap3.get("iconRes");
                                                shakeHomeSubmitAction.setIcon(com.bumptech.glide.d.N(context3, obj38 instanceof String ? (String) obj38 : null, str12));
                                                arrayList4.add(shakeHomeSubmitAction);
                                            }
                                        } else if (hashCode == 3052376) {
                                            it = it6;
                                            str11 = str14;
                                            String str45 = str18;
                                            str12 = str19;
                                            if (str42.equals(str45)) {
                                                Object obj39 = hashMap3.get("title");
                                                String str46 = obj39 instanceof String ? (String) obj39 : null;
                                                Object obj40 = hashMap3.get("subtitle");
                                                String str47 = obj40 instanceof String ? (String) obj40 : null;
                                                Object obj41 = hashMap3.get("icon");
                                                str18 = str45;
                                                ShakeHomeChatAction shakeHomeChatAction = new ShakeHomeChatAction(str46, str47, com.bumptech.glide.d.m(context3, obj41 instanceof String ? (String) obj41 : null));
                                                Object obj42 = hashMap3.get("titleRes");
                                                shakeHomeChatAction.setTitle(com.bumptech.glide.d.N(context3, obj42 instanceof String ? (String) obj42 : null, "string"));
                                                Object obj43 = hashMap3.get("subtitleRes");
                                                shakeHomeChatAction.setSubtitle(com.bumptech.glide.d.N(context3, obj43 instanceof String ? (String) obj43 : null, "string"));
                                                Object obj44 = hashMap3.get("iconRes");
                                                shakeHomeChatAction.setIcon(com.bumptech.glide.d.N(context3, obj44 instanceof String ? (String) obj44 : null, str12));
                                                arrayList4.add(shakeHomeChatAction);
                                            } else {
                                                str18 = str45;
                                            }
                                        } else if (hashCode == 1544803905 && str42.equals("default")) {
                                            Object obj45 = hashMap3.get("title");
                                            String str48 = obj45 instanceof String ? (String) obj45 : null;
                                            Object obj46 = hashMap3.get("subtitle");
                                            String str49 = obj46 instanceof String ? (String) obj46 : null;
                                            Object obj47 = hashMap3.get("icon");
                                            it = it6;
                                            str11 = str14;
                                            ShakeHomeAction shakeHomeAction = new ShakeHomeAction(str48, str49, com.bumptech.glide.d.m(context3, obj47 instanceof String ? (String) obj47 : null), (Function0<Unit>) null);
                                            Object obj48 = hashMap3.get("titleRes");
                                            shakeHomeAction.setTitle(com.bumptech.glide.d.N(context3, obj48 instanceof String ? (String) obj48 : null, "string"));
                                            Object obj49 = hashMap3.get("subtitleRes");
                                            shakeHomeAction.setSubtitle(com.bumptech.glide.d.N(context3, obj49 instanceof String ? (String) obj49 : null, "string"));
                                            Object obj50 = hashMap3.get("iconRes");
                                            str12 = str19;
                                            shakeHomeAction.setIcon(com.bumptech.glide.d.N(context3, obj50 instanceof String ? (String) obj50 : null, str12));
                                            arrayList4.add(shakeHomeAction);
                                        }
                                        it6 = it;
                                        str19 = str12;
                                        str14 = str11;
                                        arrayList = null;
                                    }
                                    it = it6;
                                    str11 = str14;
                                    str12 = str19;
                                    it6 = it;
                                    str19 = str12;
                                    str14 = str11;
                                    arrayList = null;
                                }
                                arrayList = arrayList4;
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            Iterator<ShakeHomeAction> it7 = arrayList.iterator();
                            Intrinsics.c(it7, "iterator(...)");
                            while (it7.hasNext()) {
                                ShakeHomeAction next = it7.next();
                                Intrinsics.c(next, "next(...)");
                                ShakeHomeAction shakeHomeAction2 = next;
                                shakeHomeAction2.setHandler(new C0132e(3, this, shakeHomeAction2));
                            }
                        }
                        Shake.getReportConfiguration().setHomeActions(arrayList);
                        break;
                    }
                    break;
                case 402016120:
                    if (str13.equals("isEnableActivityHistory")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isEnableActivityHistory()));
                        break;
                    }
                    break;
                case 658166661:
                    if (str13.equals("isConsoleLogsEnabled")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isConsoleLogsEnabled()));
                        break;
                    }
                    break;
                case 861358887:
                    if (str13.equals("isUserFeedbackEnabled")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.isUserFeedbackEnabled()));
                        break;
                    }
                    break;
                case 864240809:
                    if (str13.equals("isInvokeShakeOnScreenshot")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isInvokeShakeOnScreenshot()));
                        break;
                    }
                    break;
                case 926791315:
                    if (str13.equals("isShowFloatingReportButton")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isShowFloatingReportButton()));
                        break;
                    }
                    break;
                case 1055305829:
                    if (str13.equals("setShakeTheme")) {
                        HashMap hashMap4 = (HashMap) call.a("shakeTheme");
                        Eg.b bVar3 = this.f3558b;
                        if (bVar3 != null) {
                            Context context4 = bVar3.f4282a;
                            if (hashMap4 != null) {
                                Object obj51 = hashMap4.get("fontFamilyBold");
                                String str50 = obj51 instanceof String ? (String) obj51 : null;
                                Object obj52 = hashMap4.get("fontFamilyMedium");
                                String str51 = obj52 instanceof String ? (String) obj52 : null;
                                Object obj53 = hashMap4.get("backgroundColor");
                                String str52 = obj53 instanceof String ? (String) obj53 : null;
                                Object obj54 = hashMap4.get("secondaryBackgroundColor");
                                String str53 = obj54 instanceof String ? (String) obj54 : null;
                                Object obj55 = hashMap4.get("textColor");
                                String str54 = obj55 instanceof String ? (String) obj55 : null;
                                Object obj56 = hashMap4.get("secondaryTextColor");
                                String str55 = obj56 instanceof String ? (String) obj56 : null;
                                Object obj57 = hashMap4.get("accentColor");
                                String str56 = obj57 instanceof String ? (String) obj57 : null;
                                Object obj58 = hashMap4.get("accentTextColor");
                                String str57 = obj58 instanceof String ? (String) obj58 : null;
                                Object obj59 = hashMap4.get("outlineColor");
                                String str58 = obj59 instanceof String ? (String) obj59 : null;
                                Object obj60 = hashMap4.get("borderRadius");
                                Double d7 = obj60 instanceof Double ? (Double) obj60 : null;
                                Object obj61 = hashMap4.get("elevation");
                                Double d8 = obj61 instanceof Double ? (Double) obj61 : null;
                                shakeTheme = new ShakeTheme();
                                shakeTheme.setFontFamilyBoldValue(str50 == null ? null : ((Mh.d) o.M().f1973b).b(str50));
                                shakeTheme.setFontFamilyMediumValue(str51 == null ? null : ((Mh.d) o.M().f1973b).b(str51));
                                shakeTheme.setBackgroundColorValue(com.bumptech.glide.d.L(str52));
                                shakeTheme.setSecondaryBackgroundColorValue(com.bumptech.glide.d.L(str53));
                                shakeTheme.setTextColorValue(com.bumptech.glide.d.L(str54));
                                shakeTheme.setSecondaryTextColorValue(com.bumptech.glide.d.L(str55));
                                shakeTheme.setAccentColorValue(com.bumptech.glide.d.L(str56));
                                shakeTheme.setAccentTextColorValue(com.bumptech.glide.d.L(str57));
                                shakeTheme.setOutlineColorValue(com.bumptech.glide.d.L(str58));
                                shakeTheme.setBorderRadiusValue(com.bumptech.glide.d.n(context4, d7 != null ? Float.valueOf((float) d7.doubleValue()) : null));
                                shakeTheme.setElevationValue(com.bumptech.glide.d.n(context4, d8 != null ? Float.valueOf((float) d8.doubleValue()) : null));
                                Shake.getReportConfiguration().setTheme(shakeTheme);
                                ((io.flutter.plugin.common.a) result).success(null);
                                break;
                            }
                        }
                        shakeTheme = null;
                        Shake.getReportConfiguration().setTheme(shakeTheme);
                        ((io.flutter.plugin.common.a) result).success(null);
                    }
                    break;
                case 1078293038:
                    if (str13.equals("showNotificationsSettings")) {
                        Context context5 = this.f3557a;
                        if (context5 != null) {
                            context5.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1096516073:
                    if (str13.equals("silentReport")) {
                        String str59 = (String) call.a("description");
                        List list4 = (List) call.a("shakeFiles");
                        HashMap hashMap5 = (HashMap) call.a("configuration");
                        ArrayList f6 = this.f3558b != null ? Eg.b.f(list4) : null;
                        if (this.f3558b == null || hashMap5 == null) {
                            shakeReportConfiguration = null;
                        } else {
                            shakeReportConfiguration = new ShakeReportConfiguration();
                            Object obj62 = hashMap5.get("activityHistoryData");
                            Intrinsics.b(obj62, "null cannot be cast to non-null type kotlin.Boolean");
                            shakeReportConfiguration.activityHistoryData = ((Boolean) obj62).booleanValue();
                            Object obj63 = hashMap5.get("blackBoxData");
                            Intrinsics.b(obj63, "null cannot be cast to non-null type kotlin.Boolean");
                            shakeReportConfiguration.blackBoxData = ((Boolean) obj63).booleanValue();
                            Object obj64 = hashMap5.get("screenshot");
                            Intrinsics.b(obj64, "null cannot be cast to non-null type kotlin.Boolean");
                            shakeReportConfiguration.screenshot = ((Boolean) obj64).booleanValue();
                            Object obj65 = hashMap5.get("video");
                            Intrinsics.b(obj65, "null cannot be cast to non-null type kotlin.Boolean");
                            shakeReportConfiguration.video = ((Boolean) obj65).booleanValue();
                            Object obj66 = hashMap5.get("showReportSentMessage");
                            Intrinsics.b(obj66, "null cannot be cast to non-null type kotlin.Boolean");
                            shakeReportConfiguration.showReportSentMessage = ((Boolean) obj66).booleanValue();
                        }
                        Shake.silentReport(str59, new a(0, f6), shakeReportConfiguration);
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1108202311:
                    if (str13.equals("setAutoVideoRecording")) {
                        Boolean bool10 = (Boolean) call.a("enabled");
                        if (bool10 != null) {
                            Shake.getReportConfiguration().setAutoVideoRecording(bool10.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1246856414:
                    if (str13.equals("getShakingThreshold")) {
                        ((io.flutter.plugin.common.a) result).success(Integer.valueOf(Shake.getReportConfiguration().getShakingThreshold()));
                        break;
                    }
                    break;
                case 1267652506:
                    if (str13.equals("insertNetworkRequest")) {
                        HashMap hashMap6 = (HashMap) call.a("networkRequest");
                        if (hashMap6 != null) {
                            if (this.f3558b != null) {
                                networkRequest = new NetworkRequest();
                                Object obj67 = hashMap6.get("method");
                                Intrinsics.b(obj67, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setMethod((String) obj67);
                                Object obj68 = hashMap6.get("url");
                                Intrinsics.b(obj68, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setUrl((String) obj68);
                                Object obj69 = hashMap6.get("status");
                                Intrinsics.b(obj69, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setStatusCode((String) obj69);
                                Object obj70 = hashMap6.get("requestBody");
                                Intrinsics.b(obj70, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setRequestBody((String) obj70);
                                Object obj71 = hashMap6.get("responseBody");
                                Intrinsics.b(obj71, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setResponseBody((String) obj71);
                                Object obj72 = hashMap6.get("requestHeaders");
                                Intrinsics.b(obj72, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                                networkRequest.setRequestHeaders((Map) obj72);
                                Object obj73 = hashMap6.get("responseHeaders");
                                Intrinsics.b(obj73, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                                networkRequest.setResponseHeaders((Map) obj73);
                                Object obj74 = hashMap6.get("timestamp");
                                Intrinsics.b(obj74, "null cannot be cast to non-null type kotlin.String");
                                networkRequest.setTimestamp((String) obj74);
                                Intrinsics.b(hashMap6.get(Param.DURATION), "null cannot be cast to non-null type kotlin.Int");
                                networkRequest.setDuration(((Integer) r1).intValue());
                            } else {
                                networkRequest = null;
                            }
                            AbstractC2083t.y(networkRequest);
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1356887591:
                    if (str13.equals("unregisterUser")) {
                        Shake.unregisterUser();
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1373561753:
                    if (str13.equals("setHomeSubtitle")) {
                        Shake.getReportConfiguration().setHomeSubtitleValue((String) call.a("subtitle"));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1453859055:
                    if (str13.equals("setUserFeedbackEnabled")) {
                        Boolean bool11 = (Boolean) call.a("enabled");
                        if (bool11 != null) {
                            Shake.setUserFeedbackEnabled(bool11.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1500680593:
                    if (str13.equals("startUnreadMessagesEmitter")) {
                        Shake.setUnreadChatMessagesListener(new d(this));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1539316145:
                    if (str13.equals("setMetadata")) {
                        Shake.setMetadata((String) call.a("key"), (String) call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1647163768:
                    if (str13.equals("setSensitiveDataRedactionEnabled")) {
                        Boolean bool12 = (Boolean) call.a("enabled");
                        if (bool12 != null) {
                            Shake.getReportConfiguration().setSensitiveDataRedactionEnabled(bool12.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1781826063:
                    if (str13.equals("isAutoVideoRecording")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isAutoVideoRecording()));
                        break;
                    }
                    break;
                case 1936932299:
                    if (str13.equals("setShowFloatingReportButton")) {
                        Boolean bool13 = (Boolean) call.a("enabled");
                        if (bool13 != null) {
                            Shake.getReportConfiguration().setShowFloatingReportButton(bool13.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 1984979867:
                    if (str13.equals("setTags")) {
                        List<String> list5 = (List) call.a(SentryBaseEvent.JsonKeys.TAGS);
                        if (list5 != null) {
                            Shake.getReportConfiguration().setTags(list5);
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 2045511138:
                    if (str13.equals("setShakeReportData")) {
                        final List list6 = (List) call.a("shakeFiles");
                        if (list6 != null) {
                            Shake.onPrepareData(new ShakeReportData() { // from class: Dg.b
                                @Override // com.shakebugs.shake.report.ShakeReportData
                                public final List attachedFiles() {
                                    if (e.this.f3558b != null) {
                                        return Eg.b.f(list6);
                                    }
                                    return null;
                                }
                            });
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 2047146010:
                    if (str13.equals("setShowIntroMessage")) {
                        Boolean bool14 = (Boolean) call.a("enabled");
                        if (bool14 != null) {
                            Shake.setShowIntroMessage(bool14.booleanValue());
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 2063399606:
                    if (str13.equals("insertNotificationEvent")) {
                        HashMap hashMap7 = (HashMap) call.a("notificationEvent");
                        if (hashMap7 != null) {
                            if (this.f3558b != null) {
                                Object obj75 = hashMap7.get(User.JsonKeys.ID);
                                String str60 = obj75 instanceof String ? (String) obj75 : null;
                                if (str60 == null) {
                                    str60 = "";
                                }
                                Object obj76 = hashMap7.get("title");
                                String str61 = obj76 instanceof String ? (String) obj76 : null;
                                if (str61 == null) {
                                    str61 = "";
                                }
                                Object obj77 = hashMap7.get("description");
                                String str62 = obj77 instanceof String ? (String) obj77 : null;
                                if (str62 == null) {
                                    str62 = "";
                                }
                                notificationEvent = new NotificationEvent();
                                notificationEvent.setId(com.bumptech.glide.d.M(str60));
                                notificationEvent.setTitle(str61);
                                notificationEvent.setDescription(str62);
                            } else {
                                notificationEvent = null;
                            }
                            AbstractC2083t.z(notificationEvent);
                        }
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
                case 2074730425:
                    if (str13.equals("isEnableBlackBox")) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Shake.getReportConfiguration().isEnableBlackBox()));
                        break;
                    }
                    break;
                case 2105505667:
                    if (str13.equals("updateUserMetadata")) {
                        Shake.updateUserMetadata((Map) call.a("metadata"));
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    }
                    break;
            }
            return;
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        Intrinsics.d(activityPluginBinding, "activityPluginBinding");
        this.f3557a = activityPluginBinding.getActivity();
    }
}
