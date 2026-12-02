package p607z;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import java.nio.BufferUnderflowException;
import p144g0.C5555r1;
import p297n0.C8578z3;
import p297n0.EnumC8440a0;
import p297n0.EnumC8446b0;
import p297n0.EnumC8452c0;
import p297n0.EnumC8458d0;
import p297n0.EnumC8564x;
import p297n0.EnumC8569y;
import p297n0.EnumC8574z;
import p297n0.InterfaceC8464e0;
import p353p0.C9827i;

/* JADX INFO: renamed from: z.h */
/* JADX INFO: loaded from: classes.dex */
public class C13491h implements InterfaceC8464e0 {

    /* JADX INFO: renamed from: a */
    public final C8578z3 f49208a;

    /* JADX INFO: renamed from: b */
    public final CaptureResult f49209b;

    public C13491h(C8578z3 c8578z3, CaptureResult captureResult) {
        this.f49208a = c8578z3;
        this.f49209b = captureResult;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: a */
    public void mo34786a(C9827i.b bVar) {
        super.mo34786a(bVar);
        try {
            Integer num = (Integer) this.f49209b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m39343m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            C5555r1.m25300l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f49209b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.m39336f(l10.longValue());
        }
        Float f10 = (Float) this.f49209b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.m39342l(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f49209b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.f49209b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            bVar.m39341k(numValueOf.intValue());
        }
        Float f11 = (Float) this.f49209b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.m39338h(f11.floatValue());
        }
        Integer num3 = (Integer) this.f49209b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            C9827i.c cVar = C9827i.c.AUTO;
            if (num3.intValue() == 0) {
                cVar = C9827i.c.MANUAL;
            }
            bVar.m39344n(cVar);
        }
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: b */
    public EnumC8458d0 mo6186b() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return EnumC8458d0.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return EnumC8458d0.NONE;
        }
        if (iIntValue == 2) {
            return EnumC8458d0.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return EnumC8458d0.FIRED;
        }
        C5555r1.m25291c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return EnumC8458d0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: c */
    public C8578z3 mo6187c() {
        return this.f49208a;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: d */
    public EnumC8446b0 mo6188d() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return EnumC8446b0.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC8446b0.OFF;
            case 1:
                return EnumC8446b0.AUTO;
            case 2:
                return EnumC8446b0.INCANDESCENT;
            case 3:
                return EnumC8446b0.FLUORESCENT;
            case 4:
                return EnumC8446b0.WARM_FLUORESCENT;
            case 5:
                return EnumC8446b0.DAYLIGHT;
            case 6:
                return EnumC8446b0.CLOUDY_DAYLIGHT;
            case 7:
                return EnumC8446b0.TWILIGHT;
            case 8:
                return EnumC8446b0.SHADE;
            default:
                return EnumC8446b0.UNKNOWN;
        }
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: e */
    public CaptureResult mo34787e() {
        return this.f49209b;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: f */
    public EnumC8564x mo6189f() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return EnumC8564x.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC8564x.OFF;
        }
        if (iIntValue == 1) {
            return EnumC8564x.ON;
        }
        if (iIntValue == 2) {
            return EnumC8564x.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return EnumC8564x.ON_ALWAYS_FLASH;
        }
        if (iIntValue == 4) {
            return EnumC8564x.ON_AUTO_FLASH_REDEYE;
        }
        if (iIntValue == 5 && Build.VERSION.SDK_INT >= 28) {
            return EnumC8564x.ON_EXTERNAL_FLASH;
        }
        return EnumC8564x.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: g */
    public EnumC8440a0 mo6190g() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return EnumC8440a0.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC8440a0.INACTIVE;
            case 1:
            case 3:
                return EnumC8440a0.SCANNING;
            case 2:
                return EnumC8440a0.PASSIVE_FOCUSED;
            case 4:
                return EnumC8440a0.LOCKED_FOCUSED;
            case 5:
                return EnumC8440a0.LOCKED_NOT_FOCUSED;
            case 6:
                return EnumC8440a0.PASSIVE_NOT_FOCUSED;
            default:
                C5555r1.m25291c("C2CameraCaptureResult", "Undefined af state: " + num);
                return EnumC8440a0.UNKNOWN;
        }
    }

    @Override // p297n0.InterfaceC8464e0
    public long getTimestamp() {
        Long l10 = (Long) this.f49209b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: h */
    public EnumC8452c0 mo6191h() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return EnumC8452c0.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC8452c0.INACTIVE;
        }
        if (iIntValue == 1) {
            return EnumC8452c0.METERING;
        }
        if (iIntValue == 2) {
            return EnumC8452c0.CONVERGED;
        }
        if (iIntValue == 3) {
            return EnumC8452c0.LOCKED;
        }
        C5555r1.m25291c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return EnumC8452c0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: i */
    public EnumC8574z mo6192i() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return EnumC8574z.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return EnumC8574z.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return EnumC8574z.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                C5555r1.m25291c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return EnumC8574z.UNKNOWN;
            }
        }
        return EnumC8574z.OFF;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: j */
    public EnumC8569y mo6193j() {
        Integer num = (Integer) this.f49209b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return EnumC8569y.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC8569y.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC8569y.CONVERGED;
            }
            if (iIntValue == 3) {
                return EnumC8569y.LOCKED;
            }
            if (iIntValue == 4) {
                return EnumC8569y.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                C5555r1.m25291c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return EnumC8569y.UNKNOWN;
            }
        }
        return EnumC8569y.SEARCHING;
    }

    public C13491h(CaptureResult captureResult) {
        this(C8578z3.m35276b(), captureResult);
    }
}
