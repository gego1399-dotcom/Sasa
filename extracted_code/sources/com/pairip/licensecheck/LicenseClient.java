package com.pairip.licensecheck;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.pairip.licensecheck.ILicenseV2ResultListener;
import com.pairip.licensecheck.LicenseActivity;
import com.pairip.licensecheck.LicenseClient;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class LicenseClient implements ServiceConnection {
    private static final String BACKGROUND_SERVICE_INTERFACE_CLASS_NAME = "com.android.vending.licensing.IBackgroundLicensingService";
    private static final int ERROR_INVALID_PACKAGE_NAME = 3;
    private static final int EVENTUAL_SHUTDOWN_DELAY_MILLIS = 30000;
    private static final String EXTRA_END_CUSTOM_TRIAL = "end_custom_trial";
    private static final int FIRST_ISOLATED_UID = 99000;
    private static final int FLAG_RPC_CALL = 0;
    private static final int LAST_ISOLATED_UID = 99999;
    private static final int LICENSED = 0;
    private static final int MAX_RETRIES = 3;
    private static final int MILLIS_PER_SEC = 1000;
    private static final long MIN_TRIAL_END_INTERVAL_MILLIS = 3000;
    private static final int NOT_LICENSED = 2;
    private static final String PAYLOAD_PAYWALL = "PAYWALL_INTENT";
    private static final int PER_USER_RANGE = 100000;
    private static final int REPEATED_CHECK_RETRY_DELAY_MILLIS = 300000;
    private static final int RETRY_DELAY_MILLIS = 2000;
    private static final String SERVICE_INTERFACE_CLASS_NAME = "com.android.vending.licensing.ILicensingService";
    private static final String SERVICE_PACKAGE = "com.android.vending";
    private static final String TAG = "LicenseClient";
    private static final int TRANSACTION_CHECK_LICENSE_V2 = 2;
    private static final int TRANSACTION_REPORT_SUCCESSFUL_LICENSE_CHECK = 3;
    protected static boolean backgroundLicensingServiceEnabled = true;
    protected static int checkTimeoutSeconds = 0;
    protected static volatile boolean customTrialEndTriggered = false;
    protected static boolean eventualShutdownEnabled = true;
    public static boolean gracefulShutdownEnabled = true;
    protected static LicenseClient instance = null;
    protected static long lastTrialEndElapsedRealtimeMillis = 0;
    protected static String licensePubKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhLpTvB+XUWGxuAV4WEQNnqyQcAyZY6SeJ7zsqnIR3amlkK4izRsjEizQlmihjLCiQVdV/ljFmi2eMc1EuvcQYPlkfkaLDYnxZb6f0sHUsjdBhf6ErEoIWAn8GsIAN7jiO7xvu+8X1NpYsz0k5LNshvk0hsGQMoz6ze0dIQFVwbmL/ihMHBSYNsy9Bulx6U3hOp2P+5oFVUs68vrgvrndCSeUZvSuOeGCJ5bySHM8ht6qZWacXf2lpWPYMRYNhm9FMteruv4IEixWk0zUDDWUFEslOlDPFAfA7vqa5InqLF5pO4BNXkI1JvGMMfSoxKcql/D7nBCOuwyrp307K3HYwwIDAQAB";
    protected static boolean localCheckEnabled = true;
    private static final Handler mainHandler;
    protected static ImmediateTaskExecutor mainThreadRunner = null;
    protected static String packageName = "com.talabat";
    protected static boolean repeatedCheckEnabled = true;
    protected static Bundle responsePayload;
    protected static Executor serviceCallbackExecutor;
    protected static Handler stateHandler;
    protected static ImmediateTaskExecutor stateThreadRunner;
    protected static boolean trialSessionTrackingEnabled;
    protected static boolean useInitiatingPackageForLocalCheck;
    private final Context context;
    protected static Runnable exitAction = new Runnable() { // from class: com.pairip.licensecheck.LicenseClient.1
        @Override // java.lang.Runnable
        public void run() {
            System.exit(0);
        }
    };
    protected static volatile LicenseCheckState licenseCheckState = LicenseCheckState.CHECK_REQUIRED;
    protected static ImmediateTaskExecutor backgroundRunner = new ImmediateTaskExecutor() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda5
        @Override // com.pairip.licensecheck.LicenseClient.ImmediateTaskExecutor
        public final void run(Runnable runnable) {
            new Thread(runnable).start();
        }
    };
    protected DelayedTaskExecutor delayedTaskExecutor = new DelayedTaskExecutorImpl();
    protected int retryNum = 0;
    protected boolean isBound = false;
    protected boolean waitingForRepeatedCheck = false;
    private long repeatedCheckStartElapsedRealtime = 0;
    private int activeCheckId = 0;

    public interface DelayedTaskExecutor {
        void schedule(Runnable task, long delayMillis);
    }

    public interface ImmediateTaskExecutor {
        void run(Runnable task);
    }

    public enum LicenseCheckState {
        CHECK_REQUIRED,
        FULL_CHECK_OK,
        LOCAL_CHECK_OK,
        LOCAL_CHECK_REPORTED,
        REPEATED_CHECK_REQUIRED
    }

    static {
        final Handler handler = new Handler(Looper.getMainLooper());
        mainHandler = handler;
        stateThreadRunner = new ImmediateTaskExecutor() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda6
            @Override // com.pairip.licensecheck.LicenseClient.ImmediateTaskExecutor
            public final void run(Runnable runnable) {
                LicenseClient.runOnStateThread(runnable);
            }
        };
        serviceCallbackExecutor = new Executor() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                LicenseClient.postToStateThread(runnable);
            }
        };
        Objects.requireNonNull(handler);
        mainThreadRunner = new ImmediateTaskExecutor() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda8
            @Override // com.pairip.licensecheck.LicenseClient.ImmediateTaskExecutor
            public final void run(Runnable runnable) {
                handler.post(runnable);
            }
        };
        customTrialEndTriggered = false;
        lastTrialEndElapsedRealtimeMillis = 0L;
    }

    private static synchronized LicenseClient getInstance(Context context) {
        LicenseClient licenseClient;
        synchronized (LicenseClient.class) {
            licenseClient = instance;
            if (licenseClient == null) {
                licenseClient = new LicenseClient(context);
                instance = licenseClient;
            }
        }
        return licenseClient;
    }

    public static void checkLicense(final Context context) {
        if (context == null) {
            Log.w(TAG, "Cannot check license with null context.");
        } else if (isIsolatedProcess()) {
            Log.i(TAG, "Skipping license check in isolated process.");
        } else {
            mainThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    LicenseClient.stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            LicenseClient.getInstance(r1).initializeLicenseCheck();
                        }
                    });
                }
            });
        }
    }

    static void stopTrial(final Context context) {
        if (context == null) {
            Log.w(TAG, "Cannot trigger trial end with null context.");
        } else if (isIsolatedProcess()) {
            Log.i(TAG, "Skipping trial end in isolated process.");
        } else {
            mainThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    LicenseClient.stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            LicenseClient.getInstance(r1).handleTrialEnd();
                        }
                    });
                }
            });
        }
    }

    static TrialStatus checkTrialStatus() {
        if (isIsolatedProcess()) {
            Log.i(TAG, "Skipping trial status check in isolated process.");
            return TrialStatus.UNKNOWN;
        }
        int ordinal = licenseCheckState.ordinal();
        if (ordinal == 0) {
            return TrialStatus.UNKNOWN;
        }
        if (ordinal == 1 || ordinal == 2 || ordinal == 3) {
            return TrialStatus.NOT_UNDER_TRIAL;
        }
        if (ordinal != 4) {
            throw new RuntimeException(null, null);
        }
        return TrialStatus.UNDER_TRIAL;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleTrialEnd() {
        long elapsedRealtimeMillis = getElapsedRealtimeMillis();
        long j10 = lastTrialEndElapsedRealtimeMillis;
        long j11 = elapsedRealtimeMillis - j10;
        if (j10 <= 0 || j11 >= MIN_TRIAL_END_INTERVAL_MILLIS) {
            Log.i(TAG, "Trial end event triggered; initiating full license check.");
            lastTrialEndElapsedRealtimeMillis = elapsedRealtimeMillis;
            customTrialEndTriggered = true;
            licenseCheckState = LicenseCheckState.CHECK_REQUIRED;
            this.waitingForRepeatedCheck = false;
            initiateFreshLicensingServiceConnection(false);
            return;
        }
        Log.w(TAG, String.format("Trial end trigger throttled. Ignoring request (sent %d ms ago).", Long.valueOf(j11)));
    }

    private static boolean isIsolatedProcess() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Process.isIsolated();
        }
        int myUid = Process.myUid() % PER_USER_RANGE;
        return myUid >= FIRST_ISOLATED_UID && myUid <= LAST_ISOLATED_UID;
    }

    public static String getLicensePubKey() {
        return licensePubKey;
    }

    public LicenseClient(Context context) {
        this.context = context;
    }

    public void initializeLicenseCheck() {
        int ordinal = licenseCheckState.ordinal();
        if (ordinal == 0) {
            if (localCheckEnabled && !customTrialEndTriggered) {
                backgroundRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        LicenseClient.this.lambda$initializeLicenseCheck$0();
                    }
                });
                return;
            } else {
                initiateFreshLicensingServiceConnection(false);
                return;
            }
        }
        if (ordinal != 1) {
            if (ordinal == 4) {
                initiateFreshLicensingServiceConnection(false);
            }
        } else {
            try {
                LicenseResponseHelper.validateResponse(responsePayload, packageName);
            } catch (LicenseCheckException e10) {
                handleError(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeLicenseCheck$0() {
        final boolean performLocalInstallerCheck = performLocalInstallerCheck();
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$initializeLicenseCheck$1(performLocalInstallerCheck);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeLicenseCheck$1(boolean z5) {
        boolean z6;
        if (z5) {
            licenseCheckState = LicenseCheckState.LOCAL_CHECK_OK;
            if (backgroundLicensingServiceEnabled) {
                z6 = true;
                initiateFreshLicensingServiceConnection(z6);
            }
        }
        z6 = false;
        initiateFreshLicensingServiceConnection(z6);
    }

    private boolean performLocalInstallerCheck() {
        String installingPackageName;
        String str;
        try {
            if (Build.VERSION.SDK_INT < 30) {
                Log.i(TAG, "Local install check bypassed due to old SDK version.");
                return false;
            }
            PackageManager packageManager = this.context.getPackageManager();
            if (packageManager == null) {
                Log.i(TAG, "Local install check bypassed due to package manager not found.");
                return false;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            if (packageInfo == null || packageInfo.applicationInfo == null) {
                Log.i(TAG, "Local install check bypassed due to app package info not found.");
                return false;
            }
            int i10 = packageInfo.applicationInfo.flags;
            if ((i10 & 1) != 0 || (i10 & 128) != 0) {
                Log.i(TAG, "Local install check passed due to system app.");
            } else {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                if (installSourceInfo == null) {
                    Log.i(TAG, "Local install check bypassed due to install source info not found.");
                    return false;
                }
                if (useInitiatingPackageForLocalCheck) {
                    installingPackageName = installSourceInfo.getInitiatingPackageName();
                } else {
                    installingPackageName = installSourceInfo.getInstallingPackageName();
                }
                if (installingPackageName == null || !installingPackageName.equals("com.android.vending")) {
                    if (useInitiatingPackageForLocalCheck) {
                        str = "Local install check failed due to wrong initiating package.";
                    } else {
                        str = "Local install check failed due to wrong installer.";
                    }
                    Log.i(TAG, str);
                    return false;
                }
            }
            return true;
        } catch (Exception e10) {
            Log.w(TAG, "Could not obtain package info for local installer check.", e10);
            return false;
        }
    }

    private void initiateFreshLicensingServiceConnection(boolean useBackgroundService) {
        this.retryNum = 0;
        final int i10 = this.activeCheckId + 1;
        this.activeCheckId = i10;
        if (checkTimeoutSeconds > 0 && !useBackgroundService && !isLocalCheckPassed()) {
            this.delayedTaskExecutor.schedule(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    LicenseClient.this.lambda$initiateFreshLicensingServiceConnection$0(i10);
                }
            }, checkTimeoutSeconds * 1000);
        }
        lambda$retryOrThrow$1(useBackgroundService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onLicenseCheckTimeout, reason: merged with bridge method [inline-methods] */
    public void lambda$initiateFreshLicensingServiceConnection$0(final int checkId) {
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$onLicenseCheckTimeout$0(checkId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLicenseCheckTimeout$0(int i10) {
        if (i10 == this.activeCheckId) {
            if (licenseCheckState == LicenseCheckState.CHECK_REQUIRED || (licenseCheckState == LicenseCheckState.REPEATED_CHECK_REQUIRED && !this.waitingForRepeatedCheck)) {
                handleError(new LicenseCheckException("License check timed out."));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bindToLicensingService, reason: merged with bridge method [inline-methods] */
    public void lambda$retryOrThrow$1(boolean useBackgroundService) {
        String str;
        String str2;
        boolean bindService;
        unbindFromLicensingService();
        if (useBackgroundService) {
            str = "Connecting to the background licensing service...";
        } else {
            str = "Connecting to the main licensing service...";
        }
        Log.d(TAG, str);
        if (useBackgroundService) {
            str2 = BACKGROUND_SERVICE_INTERFACE_CLASS_NAME;
        } else {
            str2 = SERVICE_INTERFACE_CLASS_NAME;
        }
        Intent action = new Intent(str2).setPackage("com.android.vending").setAction(str2);
        boolean z5 = useBackgroundService || isLocalCheckPassed();
        try {
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.context;
            if (i10 >= 29) {
                bindService = context.bindService(action, 1, serviceCallbackExecutor, this);
            } else {
                bindService = context.bindService(action, this, 1);
            }
            if (!bindService) {
                retryOrThrow(new LicenseCheckException("Could not bind with the licensing service: ".concat(str2)), z5, useBackgroundService);
            } else {
                this.isBound = true;
            }
        } catch (SecurityException e10) {
            retryOrThrow(new LicenseCheckException("Not allowed to bind with the licensing service: ".concat(str2), e10), z5, useBackgroundService);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, final IBinder licensingServiceBinder) {
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$onServiceConnected$0(licensingServiceBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnected$0(final IBinder iBinder) {
        Log.d(TAG, "Connected to the licensing service.");
        int ordinal = licenseCheckState.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    backgroundRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            LicenseClient.this.lambda$onServiceConnected$2(iBinder);
                        }
                    });
                    return;
                } else if (ordinal != 3) {
                    if (ordinal != 4) {
                        return;
                    }
                }
            }
            unbindFromLicensingService();
            return;
        }
        backgroundRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$onServiceConnected$1(iBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnected$1(IBinder iBinder) {
        try {
            checkLicenseInternal(iBinder);
        } catch (RemoteException e10) {
            handleError(new LicenseCheckException("Error when getting interface descriptor.", e10));
        } catch (LicenseCheckException e11) {
            handleError(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnected$2(IBinder iBinder) {
        try {
            reportSuccessfulLicenseCheck(iBinder);
        } catch (Exception e10) {
            Log.e(TAG, "Error while reporting license check: " + Log.getStackTraceString(e10));
            stateThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda19(this));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$onServiceDisconnected$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceDisconnected$0() {
        boolean z5 = false;
        this.isBound = false;
        if (licenseCheckState.equals(LicenseCheckState.REPEATED_CHECK_REQUIRED) && this.waitingForRepeatedCheck) {
            Log.d(TAG, "Ignoring service disconnection in REPEATED_CHECK_REQUIRED state.");
            return;
        }
        Log.w(TAG, "Unexpectedly disconnected from the licensing service.");
        boolean isLocalCheckPassed = isLocalCheckPassed();
        if (isLocalCheckPassed && backgroundLicensingServiceEnabled) {
            z5 = true;
        }
        retryOrThrow(new LicenseCheckException("Licensing service unexpectedly disconnected."), isLocalCheckPassed, z5);
    }

    private void checkLicenseInternal(IBinder licensingServiceBinder) throws LicenseCheckException, RemoteException {
        if (licensingServiceBinder == null) {
            retryOrThrow(new LicenseCheckException("Received a null binder."));
            return;
        }
        if (licensingServiceBinder.getInterfaceDescriptor().equals(BACKGROUND_SERVICE_INTERFACE_CLASS_NAME)) {
            throw new LicenseCheckException("Background licensing service does not support full license check.");
        }
        Log.d(TAG, "Sending request to licensing service...");
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                try {
                    populateInputDataForLicenseCheckV2(obtain, licensingServiceBinder);
                    if (!licensingServiceBinder.transact(2, obtain, obtain2, 0)) {
                        handleError(new LicenseCheckException("Licensing service could not process request."));
                    }
                } catch (RemoteException e10) {
                    handleError(new LicenseCheckException("Error when calling licensing service.", e10));
                }
            } catch (DeadObjectException e11) {
                retryOrThrow(new LicenseCheckException("Licensing service process died.", e11));
            }
        } finally {
            obtain.recycle();
            obtain2.recycle();
            Log.d(TAG, "Request to licensing service sent.");
        }
    }

    public void reportSuccessfulLicenseCheck(IBinder licensingServiceBinder) throws LicenseCheckException {
        ImmediateTaskExecutor immediateTaskExecutor;
        LicenseClient$$ExternalSyntheticLambda19 licenseClient$$ExternalSyntheticLambda19;
        if (licensingServiceBinder == null) {
            retryOrThrow(new LicenseCheckException("Received a null binder."), true, backgroundLicensingServiceEnabled);
            return;
        }
        Log.d(TAG, "Sending request to license reporting service...");
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                populateInputDataForReportAutoVerifiedLicense(obtain, licensingServiceBinder);
                if (licensingServiceBinder.transact(3, obtain, obtain2, 0)) {
                    stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda20
                        @Override // java.lang.Runnable
                        public final void run() {
                            LicenseClient.licenseCheckState = LicenseClient.LicenseCheckState.LOCAL_CHECK_REPORTED;
                        }
                    });
                } else {
                    Log.e(TAG, "Error sending request to license reporting service.");
                }
                obtain.recycle();
                obtain2.recycle();
                immediateTaskExecutor = stateThreadRunner;
                licenseClient$$ExternalSyntheticLambda19 = new LicenseClient$$ExternalSyntheticLambda19(this);
            } catch (DeadObjectException e10) {
                retryOrThrow(new LicenseCheckException("Licensing service process died.", e10), true, backgroundLicensingServiceEnabled);
                obtain.recycle();
                obtain2.recycle();
                immediateTaskExecutor = stateThreadRunner;
                licenseClient$$ExternalSyntheticLambda19 = new LicenseClient$$ExternalSyntheticLambda19(this);
            } catch (RemoteException e11) {
                Log.e(TAG, "Error when calling licensing service." + String.valueOf(e11));
                obtain.recycle();
                obtain2.recycle();
                immediateTaskExecutor = stateThreadRunner;
                licenseClient$$ExternalSyntheticLambda19 = new LicenseClient$$ExternalSyntheticLambda19(this);
            }
            immediateTaskExecutor.run(licenseClient$$ExternalSyntheticLambda19);
            Log.d(TAG, "Request to licensing reporting service sent.");
        } catch (Throwable th2) {
            obtain.recycle();
            obtain2.recycle();
            stateThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda19(this));
            Log.d(TAG, "Request to licensing reporting service sent.");
            throw th2;
        }
    }

    private void populateInputDataForLicenseCheckV2(Parcel inputData, IBinder licensingService) throws RemoteException {
        inputData.writeInterfaceToken(licensingService.getInterfaceDescriptor());
        inputData.writeString(packageName);
        inputData.writeStrongBinder(createResultListener(this).asBinder());
        Bundle bundle = new Bundle();
        if (customTrialEndTriggered) {
            bundle.putBoolean(EXTRA_END_CUSTOM_TRIAL, true);
        }
        if (!bundle.isEmpty()) {
            inputData.writeInt(1);
            bundle.writeToParcel(inputData, 0);
        } else {
            inputData.writeInt(0);
        }
    }

    private void populateInputDataForReportAutoVerifiedLicense(Parcel inputData, IBinder licensingService) throws RemoteException {
        inputData.writeInterfaceToken(licensingService.getInterfaceDescriptor());
        inputData.writeString(packageName);
        inputData.writeInt(0);
    }

    private static ILicenseV2ResultListener createResultListener(LicenseClient client) {
        return new ILicenseV2ResultListener.Stub() { // from class: com.pairip.licensecheck.LicenseClient.2
            @Override // com.pairip.licensecheck.ILicenseV2ResultListener
            public void verifyLicense(int responseCode, Bundle responsePayload2) {
                LicenseClient.this.processResponse(responseCode, responsePayload2);
            }
        };
    }

    private void retryOrThrow(LicenseCheckException error) {
        retryOrThrow(error, false, false);
    }

    private void retryOrThrow(final LicenseCheckException error, final boolean ignoreErrorOnFinalFailure, final boolean useBackgroundService) {
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$retryOrThrow$0(useBackgroundService, error, ignoreErrorOnFinalFailure);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$retryOrThrow$0(final boolean z5, LicenseCheckException licenseCheckException, boolean z6) {
        unbindFromLicensingService();
        int i10 = this.retryNum;
        if (i10 < 3) {
            this.retryNum = i10 + 1;
            this.delayedTaskExecutor.schedule(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    LicenseClient.this.lambda$retryOrThrow$1(z5);
                }
            }, 2000L);
            Log.d(TAG, String.format("Retry #%d. License check failed with error '%s'. Next try in %ds...", Integer.valueOf(this.retryNum), licenseCheckException == null ? "null" : licenseCheckException.getMessage(), 2L));
        } else {
            if (z6) {
                Log.e(TAG, "Retry limit reached for: " + String.valueOf(licenseCheckException));
                return;
            }
            handleError(licenseCheckException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processResponse(int responseCode, final Bundle responsePayload2) {
        ImmediateTaskExecutor immediateTaskExecutor;
        LicenseClient$$ExternalSyntheticLambda19 licenseClient$$ExternalSyntheticLambda19;
        try {
            try {
            } catch (LicenseCheckException e10) {
                handleError(e10);
                immediateTaskExecutor = stateThreadRunner;
                licenseClient$$ExternalSyntheticLambda19 = new LicenseClient$$ExternalSyntheticLambda19(this);
            }
            if (responseCode == 3) {
                throw new LicenseCheckException("Request package name invalid.");
            }
            if (responseCode == 0) {
                LicenseResponseHelper.validateResponse(responsePayload2, packageName);
                Log.i(TAG, "License check succeeded.");
                final RepeatedCheckMetadata repeatedCheckMetadata = repeatedCheckEnabled ? LicenseResponseHelper.getRepeatedCheckMetadata(responsePayload2) : null;
                stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        LicenseClient.this.lambda$processResponse$0(repeatedCheckMetadata, responsePayload2);
                    }
                });
            } else if (responseCode == 2) {
                stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        LicenseClient.this.lambda$processResponse$1();
                    }
                });
                startPaywallActivity((PendingIntent) responsePayload2.getParcelable(PAYLOAD_PAYWALL));
            } else {
                throw new LicenseCheckException(String.format("Unexpected response code %d received.", Integer.valueOf(responseCode)));
            }
            immediateTaskExecutor = stateThreadRunner;
            licenseClient$$ExternalSyntheticLambda19 = new LicenseClient$$ExternalSyntheticLambda19(this);
            immediateTaskExecutor.run(licenseClient$$ExternalSyntheticLambda19);
        } catch (Throwable th2) {
            stateThreadRunner.run(new LicenseClient$$ExternalSyntheticLambda19(this));
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processResponse$0(RepeatedCheckMetadata repeatedCheckMetadata, Bundle bundle) {
        this.activeCheckId++;
        if (repeatedCheckMetadata != null) {
            licenseCheckState = LicenseCheckState.REPEATED_CHECK_REQUIRED;
            this.repeatedCheckStartElapsedRealtime = getElapsedRealtimeMillis();
            scheduleRepeatedLicenseCheck(repeatedCheckMetadata);
        } else {
            licenseCheckState = LicenseCheckState.FULL_CHECK_OK;
        }
        responsePayload = bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processResponse$1() {
        this.activeCheckId++;
    }

    private void scheduleRepeatedLicenseCheck(final RepeatedCheckMetadata repeatedCheckMetadata) {
        long min = Math.min(Math.min(repeatedCheckMetadata.getDurationToRetryMillis(), Math.max(0L, repeatedCheckMetadata.getTimeToRetryMillis() - getCurrentTimeMillis())), 300000L);
        if (!this.waitingForRepeatedCheck) {
            this.waitingForRepeatedCheck = true;
        }
        this.delayedTaskExecutor.schedule(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$scheduleRepeatedLicenseCheck$0(repeatedCheckMetadata);
            }
        }, min);
        Log.d(TAG, String.format("Repeated license check is scheduled in %d ms...", Long.valueOf(min)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleRepeatedLicenseCheck$0(RepeatedCheckMetadata repeatedCheckMetadata) {
        long elapsedRealtimeMillis = getElapsedRealtimeMillis() - this.repeatedCheckStartElapsedRealtime;
        if (getCurrentTimeMillis() >= repeatedCheckMetadata.getTimeToRetryMillis() || elapsedRealtimeMillis >= repeatedCheckMetadata.getDurationToRetryMillis()) {
            this.waitingForRepeatedCheck = false;
            initiateFreshLicensingServiceConnection(false);
        } else {
            Log.d(TAG, "Repeated license check is rescheduled.");
            scheduleRepeatedLicenseCheck(repeatedCheckMetadata);
        }
    }

    protected void unbindFromLicensingService() {
        if (this.isBound) {
            this.isBound = false;
            try {
                this.context.unbindService(this);
            } catch (RuntimeException e10) {
                Log.e(TAG, "Failed to unbind from licensing service.", e10);
            }
        }
    }

    private static boolean isLocalCheckPassed() {
        return licenseCheckState.equals(LicenseCheckState.LOCAL_CHECK_OK) || licenseCheckState.equals(LicenseCheckState.LOCAL_CHECK_REPORTED);
    }

    private void handleError(final LicenseCheckException ex) {
        stateThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$handleError$0(ex);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleError$0(LicenseCheckException licenseCheckException) {
        this.activeCheckId++;
        Log.e(TAG, "Error while checking license: " + Log.getStackTraceString(licenseCheckException));
        unbindFromLicensingService();
        if (licenseCheckState.equals(LicenseCheckState.FULL_CHECK_OK) || isLocalCheckPassed()) {
            return;
        }
        startErrorDialogActivity();
    }

    private void startPaywallActivity(final PendingIntent paywallIntent) {
        scheduleAppShutdown();
        mainThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$startPaywallActivity$0(paywallIntent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPaywallActivity$0(PendingIntent pendingIntent) {
        Intent createCloseAppIntentOrExitIfAppInBackground = createCloseAppIntentOrExitIfAppInBackground();
        createCloseAppIntentOrExitIfAppInBackground.putExtra(LicenseActivity.PAYWALL_INTENT_ARG_NAME, pendingIntent);
        createCloseAppIntentOrExitIfAppInBackground.putExtra(LicenseActivity.ACTIVITY_TYPE_ARG_NAME, LicenseActivity.ActivityType.PAYWALL);
        startLicenseActivity(createCloseAppIntentOrExitIfAppInBackground);
    }

    private void startErrorDialogActivity() {
        scheduleAppShutdown();
        mainThreadRunner.run(new Runnable() { // from class: com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                LicenseClient.this.lambda$startErrorDialogActivity$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startErrorDialogActivity$0() {
        Intent createCloseAppIntentOrExitIfAppInBackground = createCloseAppIntentOrExitIfAppInBackground();
        createCloseAppIntentOrExitIfAppInBackground.putExtra(LicenseActivity.ACTIVITY_TYPE_ARG_NAME, LicenseActivity.ActivityType.ERROR_DIALOG);
        startLicenseActivity(createCloseAppIntentOrExitIfAppInBackground);
    }

    private void startLicenseActivity(Intent intent) {
        try {
            this.context.startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e(TAG, "Failed to start license activity: " + Log.getStackTraceString(e10));
            exitAction.run();
        }
    }

    private Intent createCloseAppIntentOrExitIfAppInBackground() {
        if (!isForeground()) {
            exitAction.run();
        }
        Intent intent = new Intent(this.context, (Class<?>) LicenseActivity.class);
        if (gracefulShutdownEnabled) {
            intent.addFlags(65536);
        } else {
            intent.addFlags(67108864);
            intent.addFlags(32768);
        }
        intent.addFlags(268435456);
        return intent;
    }

    private boolean isForeground() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance <= 100;
    }

    protected long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    protected long getElapsedRealtimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    private void scheduleAppShutdown() {
        if (eventualShutdownEnabled) {
            this.delayedTaskExecutor.schedule(exitAction, 30000L);
        }
    }

    protected static synchronized Handler getStateHandler() {
        Handler handler;
        synchronized (LicenseClient.class) {
            Handler handler2 = stateHandler;
            if (handler2 == null || !handler2.getLooper().getThread().isAlive()) {
                HandlerThread handlerThread = new HandlerThread(TAG);
                handlerThread.start();
                stateHandler = new Handler(handlerThread.getLooper());
            }
            handler = stateHandler;
        }
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void runOnStateThread(Runnable task) {
        Handler stateHandler2 = getStateHandler();
        if (Looper.myLooper() == stateHandler2.getLooper()) {
            task.run();
        } else {
            stateHandler2.post(task);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postToStateThread(Runnable task) {
        getStateHandler().post(task);
    }

    private static class DelayedTaskExecutorImpl implements DelayedTaskExecutor {
        private DelayedTaskExecutorImpl() {
        }

        @Override // com.pairip.licensecheck.LicenseClient.DelayedTaskExecutor
        public void schedule(Runnable task, long delayMillis) {
            LicenseClient.getStateHandler().postDelayed(task, delayMillis);
        }
    }
}
