package com.roblox.engine.jni.model;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class BatteryStatus {
    public Boolean batteryLow;
    public Integer batteryPercentage;
    public Boolean batterySaverMode;
    public Integer chargeCounter;
    public Integer currentAverage;
    public Integer currentNow;
    public Long energyCounter;
    public Integer health;
    public Integer plugged;
    public Integer power;
    public Boolean present;
    public Integer status;
    public String technology;
    public Float temperature;
    public Integer voltage;

    /* JADX INFO: renamed from: com.roblox.engine.jni.model.BatteryStatus$a */
    public enum EnumC3122a {
        UNKNOWN(0, 1),
        GOOD(1, 2),
        OVERHEAT(2, 3),
        DEAD(3, 4),
        OVER_VOLTAGE(4, 5),
        UNSPECFIED_FAILURE(5, 6),
        COLD(6, 7);


        /* JADX INFO: renamed from: a */
        public final int f12669a;

        /* JADX INFO: renamed from: b */
        public final int f12670b;

        EnumC3122a(int i10, int i11) {
            this.f12669a = i10;
            this.f12670b = i11;
        }

        /* JADX INFO: renamed from: b */
        public static int m16306b(Integer num) {
            if (num == null) {
                return UNKNOWN.f12669a;
            }
            for (EnumC3122a enumC3122a : values()) {
                if (enumC3122a.f12670b == num.intValue()) {
                    return enumC3122a.f12669a;
                }
            }
            return UNKNOWN.f12669a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.engine.jni.model.BatteryStatus$b */
    public enum EnumC3123b {
        UNKNOWN(-1, -1),
        NOT_PLUGGED(0, 0),
        AC(1, 1),
        USB(2, 2),
        WIRELESS(4, 4),
        DOCK(8, 8);


        /* JADX INFO: renamed from: a */
        public final int f12678a;

        /* JADX INFO: renamed from: b */
        public final int f12679b;

        EnumC3123b(int i10, int i11) {
            this.f12678a = i10;
            this.f12679b = i11;
        }
    }

    /* JADX INFO: renamed from: com.roblox.engine.jni.model.BatteryStatus$c */
    public enum EnumC3124c {
        UNKNOWN(1, 1),
        CHARGING(2, 2),
        DISCHARGING(3, 3),
        NOT_CHARGING(4, 4),
        FULL(5, 5);


        /* JADX INFO: renamed from: a */
        public final int f12686a;

        /* JADX INFO: renamed from: b */
        public final int f12687b;

        EnumC3124c(int i10, int i11) {
            this.f12686a = i10;
            this.f12687b = i11;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC3124c m16309b(Integer num) {
            if (num == null) {
                return UNKNOWN;
            }
            for (EnumC3124c enumC3124c : values()) {
                if (enumC3124c.f12687b == num.intValue()) {
                    return enumC3124c;
                }
            }
            return UNKNOWN;
        }
    }
}
