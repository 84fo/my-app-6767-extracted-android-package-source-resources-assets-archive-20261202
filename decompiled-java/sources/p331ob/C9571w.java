package p331ob;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C1829a4;
import com.google.android.gms.internal.measurement.C1848b4;
import com.google.android.gms.internal.measurement.C1867c4;
import com.google.android.gms.internal.measurement.C1870c7;
import com.google.android.gms.internal.measurement.C1886d4;
import com.google.android.gms.internal.measurement.C1889d7;
import com.google.android.gms.internal.measurement.C1905e4;
import com.google.android.gms.internal.measurement.C1908e7;
import com.google.android.gms.internal.measurement.C1924f4;
import com.google.android.gms.internal.measurement.C2018k4;
import com.google.android.gms.internal.measurement.C2037l4;
import com.google.android.gms.internal.measurement.C2148r6;
import com.google.android.gms.internal.measurement.C2166s6;
import com.google.android.gms.internal.measurement.C2221v7;
import com.google.android.gms.internal.measurement.C2238w6;
import com.google.android.gms.internal.measurement.C2292z6;
import com.google.android.gms.internal.measurement.C2300ze;
import com.google.android.gms.internal.measurement.C2301zf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.w */
/* JADX INFO: loaded from: classes.dex */
public final class C9571w extends AbstractC9320ge {

    /* JADX INFO: renamed from: f */
    public static final String[] f36094f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g */
    public static final String[] f36095g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: h */
    public static final String[] f36096h = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: i */
    public static final String[] f36097i = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};

    /* JADX INFO: renamed from: j */
    public static final String[] f36098j = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: k */
    public static final String[] f36099k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: l */
    public static final String[] f36100l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m */
    public static final String[] f36101m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: n */
    public static final String[] f36102n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: o */
    public static final String[] f36103o = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: p */
    public static final String[] f36104p = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* JADX INFO: renamed from: d */
    public final C9555v f36105d;

    /* JADX INFO: renamed from: e */
    public final C9553ud f36106e;

    public C9571w(C9570ve c9570ve) {
        super(c9570ve);
        this.f36106e = new C9553ud(this.f35744a.mo38005e());
        this.f35744a.m38018w();
        this.f36105d = new C9555v(this, this.f35744a.mo38004d(), "google_app_measurement.db");
    }

    /* JADX INFO: renamed from: T */
    public static final String m38393T(List list) {
        return list.isEmpty() ? BuildConfig.FLAVOR : String.format(" AND (upload_type IN (%s))", TextUtils.join(", ", list));
    }

    /* JADX INFO: renamed from: o0 */
    public static final void m38404o0(ContentValues contentValues, String str, Object obj) {
        C9177s.m37501f("value");
        C9177s.m37507l(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX INFO: renamed from: A */
    public final long m38405A() {
        return m38455q0("select max(timestamp) from raw_events", null, 0L);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m38406A0(C9270df c9270df) {
        C9177s.m37507l(c9270df);
        mo37719h();
        m37847j();
        String str = c9270df.f35140a;
        String str2 = c9270df.f35142c;
        if (m38408B0(str, str2) == null) {
            if (C9304ff.m37755r0(str2)) {
                if (m38453p0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= this.f35744a.m38018w().m38034F(str, C9277e5.f35209W, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jM38453p0 = m38453p0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, c9270df.f35141b});
                this.f35744a.m38018w();
                if (jM38453p0 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", c9270df.f35141b);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(c9270df.f35143d));
        m38404o0(contentValues, "value", c9270df.f35144e);
        try {
            if (m38463u0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f35744a.mo38001a().m37621o().m38562b("Failed to insert/update user property (got -1). appId", C9227b6.m37616x(str));
            return true;
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing user property. appId", C9227b6.m37616x(c9270df.f35140a), e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: B */
    public final boolean m38407B() {
        return m38453p0("select count(1) > 0 from raw_events", null) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: B0 */
    public final C9270df m38408B0(String str, String str2) {
        Throwable th2;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        mo37719h();
        m37847j();
        Cursor cursor = null;
        try {
            cursorQuery = m38463u0().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j10 = cursorQuery.getLong(0);
                        Object objM38468x = m38468x(cursorQuery, 1);
                        if (objM38468x != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                C9270df c9270df = new C9270df(str3, cursorQuery.getString(2), str4, j10, objM38468x);
                                if (cursorQuery.moveToNext()) {
                                    this.f35744a.mo38001a().m37621o().m38562b("Got multiple records for user property, expected one. appId", C9227b6.m37616x(str3));
                                }
                                cursorQuery.close();
                                return c9270df;
                            } catch (SQLiteException e10) {
                                e = e10;
                            }
                        }
                        sQLiteException = e;
                        C9397l7 c9397l7 = this.f35744a;
                        c9397l7.mo38001a().m37621o().m38564d("Error querying user property. appId", C9227b6.m37616x(str3), c9397l7.m37989D().m38208c(str4), sQLiteException);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e12) {
            str3 = str;
            str4 = str2;
            sQLiteException = e12;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor != null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m38409C(String str, String str2) {
        return m38453p0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX INFO: renamed from: C0 */
    public final List m38410C0(String str) {
        String str2;
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                C9397l7 c9397l7 = this.f35744a;
                c9397l7.m38018w();
                cursorQuery = m38463u0().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (cursorQuery.moveToFirst()) {
                        while (true) {
                            String string = cursorQuery.getString(0);
                            String string2 = cursorQuery.getString(1);
                            if (string2 == null) {
                                string2 = BuildConfig.FLAVOR;
                            }
                            String str3 = string2;
                            long j10 = cursorQuery.getLong(2);
                            Object objM38468x = m38468x(cursorQuery, 3);
                            if (objM38468x == null) {
                                c9397l7.mo38001a().m37621o().m38562b("Read invalid user property value, ignoring it. appId", C9227b6.m37616x(str));
                                str2 = str;
                            } else {
                                str2 = str;
                                arrayList.add(new C9270df(str2, str3, string, j10, objM38468x));
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                str = str2;
                            } catch (SQLiteException e10) {
                                e = e10;
                                this.f35744a.mo38001a().m37621o().m38563c("Error querying user properties. appId", C9227b6.m37616x(str2), e);
                                arrayList = Collections.EMPTY_LIST;
                            }
                        }
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str2 = str;
                }
            } catch (SQLiteException e12) {
                e = e12;
                str2 = str;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m38411D() {
        return m38453p0("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX INFO: renamed from: D0 */
    public final List m38412D0(String str, String str2, String str3) throws Throwable {
        String str4;
        Cursor cursor;
        Cursor cursorQuery;
        String str5;
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        List arrayList = new ArrayList();
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str6 = str;
                arrayList2.add(str6);
                StringBuilder sb2 = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb2.append(" and origin=?");
                    } catch (SQLiteException e10) {
                        e = e10;
                        cursor = null;
                        try {
                            this.f35744a.mo38001a().m37621o().m38564d("(2)Error querying user properties", C9227b6.m37616x(str), str4, e);
                            arrayList = Collections.EMPTY_LIST;
                            cursorQuery = cursor;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1);
                    sb3.append(str3);
                    sb3.append("*");
                    arrayList2.add(sb3.toString());
                    sb2.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String string = sb2.toString();
                C9397l7 c9397l7 = this.f35744a;
                c9397l7.m38018w();
                cursorQuery = m38463u0().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            while (true) {
                                int size = arrayList.size();
                                c9397l7.m38018w();
                                if (size >= 1000) {
                                    C9625z5 c9625z5M37621o = c9397l7.mo38001a().m37621o();
                                    c9397l7.m38018w();
                                    c9625z5M37621o.m38562b("Read more than the max allowed user properties, ignoring excess", 1000);
                                    break;
                                }
                                String string2 = cursorQuery.getString(0);
                                long j10 = cursorQuery.getLong(1);
                                Object objM38468x = m38468x(cursorQuery, 2);
                                String string3 = cursorQuery.getString(3);
                                if (objM38468x == null) {
                                    try {
                                        c9397l7.mo38001a().m37621o().m38564d("(2)Read invalid user property value, ignoring it", C9227b6.m37616x(str6), string3, str3);
                                        str5 = string3;
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        str5 = string3;
                                        cursor = cursorQuery;
                                        str4 = str5;
                                        this.f35744a.mo38001a().m37621o().m38564d("(2)Error querying user properties", C9227b6.m37616x(str), str4, e);
                                        arrayList = Collections.EMPTY_LIST;
                                        cursorQuery = cursor;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return arrayList;
                                    }
                                } else {
                                    str5 = string3;
                                    arrayList.add(new C9270df(str6, str5, string2, j10, objM38468x));
                                }
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str6 = str;
                                    str4 = str5;
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    cursor = cursorQuery;
                                    str4 = str5;
                                    this.f35744a.mo38001a().m37621o().m38564d("(2)Error querying user properties", C9227b6.m37616x(str), str4, e);
                                    arrayList = Collections.EMPTY_LIST;
                                    cursorQuery = cursor;
                                }
                            }
                        }
                    } catch (SQLiteException e13) {
                        e = e13;
                        cursor = cursorQuery;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
        } catch (SQLiteException e14) {
            e = e14;
            str4 = str2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E */
    public final long m38413E(String str) {
        C9177s.m37501f(str);
        return m38455q0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m38414E0(C9339i c9339i) {
        C9177s.m37507l(c9339i);
        mo37719h();
        m37847j();
        String str = c9339i.f35496f;
        C9177s.m37507l(str);
        if (m38408B0(str, c9339i.f35498h.f35052g) == null) {
            long jM38453p0 = m38453p0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f35744a.m38018w();
            if (jM38453p0 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", c9339i.f35497g);
        contentValues.put("name", c9339i.f35498h.f35052g);
        m38404o0(contentValues, "value", C9177s.m37507l(c9339i.f35498h.zza()));
        contentValues.put("active", Boolean.valueOf(c9339i.f35500j));
        contentValues.put("trigger_event_name", c9339i.f35501k);
        contentValues.put("trigger_timeout", Long.valueOf(c9339i.f35503m));
        C9397l7 c9397l7 = this.f35744a;
        contentValues.put("timed_out_event", c9397l7.m37988C().m37773T(c9339i.f35502l));
        contentValues.put("creation_timestamp", Long.valueOf(c9339i.f35499i));
        contentValues.put("triggered_event", c9397l7.m37988C().m37773T(c9339i.f35504n));
        contentValues.put("triggered_timestamp", Long.valueOf(c9339i.f35498h.f35053h));
        contentValues.put("time_to_live", Long.valueOf(c9339i.f35505o));
        contentValues.put("expired_event", c9397l7.m37988C().m37773T(c9339i.f35506p));
        try {
            if (m38463u0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            c9397l7.mo38001a().m37621o().m38562b("Failed to insert/update conditional user property (got -1)", C9227b6.m37616x(str));
            return true;
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing conditional user property", C9227b6.m37616x(str), e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m38415F(String str, Long l10, long j10, C2166s6 c2166s6) {
        mo37719h();
        m37847j();
        C9177s.m37507l(c2166s6);
        C9177s.m37501f(str);
        C9177s.m37507l(l10);
        C9397l7 c9397l7 = this.f35744a;
        byte[] bArrM11295d = c2166s6.m11295d();
        c9397l7.mo38001a().m37629w().m38563c("Saving complex main event, appId, data size", c9397l7.m37989D().m38206a(str), Integer.valueOf(bArrM11295d.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrM11295d);
        try {
            if (m38463u0().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            c9397l7.mo38001a().m37621o().m38562b("Failed to insert complex main event (got -1). appId", C9227b6.m37616x(str));
            return false;
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing complex main event. appId", C9227b6.m37616x(str), e10);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f6: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:29:0x00f6 */
    /* JADX INFO: renamed from: F0 */
    public final C9339i m38416F0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        mo37719h();
        m37847j();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = m38463u0().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = BuildConfig.FLAVOR;
                    }
                    String str4 = string;
                    Object objM38468x = m38468x(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    C9570ve c9570ve = this.f36236b;
                    C9219af c9219afM38327K0 = c9570ve.m38327K0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<C9340i0> creator = C9340i0.CREATOR;
                    C9340i0 c9340i0 = (C9340i0) c9219afM38327K0.m37598N(blob, creator);
                    str3 = str2;
                    try {
                        C9339i c9339i = new C9339i(str, str4, new C9236bf(str3, cursorQuery.getLong(8), objM38468x, str4), cursorQuery.getLong(6), z10, string2, c9340i0, j10, (C9340i0) c9570ve.m38327K0().m37598N(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (C9340i0) c9570ve.m38327K0().m37598N(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            C9397l7 c9397l7 = this.f35744a;
                            c9397l7.mo38001a().m37621o().m38563c("Got multiple records for conditional property, expected one", C9227b6.m37616x(str), c9397l7.m37989D().m38208c(str3));
                        }
                        cursorQuery.close();
                        return c9339i;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str3 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        C9397l7 c9397l8 = this.f35744a;
        c9397l8.mo38001a().m37621o().m38564d("Error querying conditional property", C9227b6.m37616x(str), c9397l8.m37989D().m38208c(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x006a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:19:0x006a */
    /* JADX INFO: renamed from: G */
    public final Bundle m38417G(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        mo37719h();
        m37847j();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = m38463u0().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            C2166s6 c2166s6 = (C2166s6) ((C2148r6) C9219af.m37578W(C2166s6.m11165P(), cursorRawQuery.getBlob(0))).m10620v();
                            this.f36236b.m38327K0();
                            Bundle bundleM37583q = C9219af.m37583q(c2166s6.m11168F());
                            cursorRawQuery.close();
                            return bundleM37583q;
                        } catch (IOException e10) {
                            this.f35744a.mo38001a().m37621o().m38563c("Failed to retrieve default event parameters. appId", C9227b6.m37616x(str), e10);
                        }
                    } else {
                        this.f35744a.mo38001a().m37629w().m38561a("Default event parameters not found");
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    this.f35744a.mo38001a().m37621o().m38562b("Error selecting default event parameters", e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public final int m38418G0(String str, String str2) {
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        mo37719h();
        m37847j();
        try {
            return m38463u0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37621o().m38564d("Error deleting conditional property", C9227b6.m37616x(str), c9397l7.m37989D().m38208c(str2), e10);
            return 0;
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m38419H(String str, long j10) {
        try {
            return m38455q0("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}, 0L) <= 0 && m38455q0("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j10)}, 0L) > 0;
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Error checking backfill conditions", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final List m38420H0(String str, String str2, String str3) {
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return m38422I0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code duplicated, block: B:115:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:2: B:51:0x0104->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX INFO: renamed from: I */
    public final void m38421I(String str, Long l10, String str2, Bundle bundle) {
        C9397l7 c9397l7;
        Bundle bundle2;
        C9255d0 c9255d0;
        long j10;
        String str3;
        ContentValues contentValues;
        C1908e7 c1908e7;
        Iterator it;
        String str4 = str;
        C9177s.m37507l(bundle);
        mo37719h();
        m37847j();
        C9539u c9539u = l10 != null ? new C9539u(this, str4, l10.longValue()) : new C9539u(this, str4);
        List<C9523t> listM38204a = c9539u.m38204a();
        while (!listM38204a.isEmpty()) {
            for (C9523t c9523t : listM38204a) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        C1908e7 c1908e8 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = m38463u0().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(c9523t.f35943b)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                c1908e7 = (C1908e7) ((C1889d7) C9219af.m37578W(C1908e7.m10348m0(), cursorQuery.getBlob(0))).m10620v();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        this.f35744a.mo38001a().m37624r().m38562b("Get multiple raw event metadata records, expected one. appId", C9227b6.m37616x(str4));
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e10) {
                                                    e = e10;
                                                    cursor2 = cursorQuery;
                                                    this.f35744a.mo38001a().m37621o().m38563c("Data loss. Error selecting raw event. appId", C9227b6.m37616x(str4), e);
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                }
                                                c1908e8 = c1908e7;
                                            } catch (IOException e11) {
                                                this.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to merge raw event metadata. appId", C9227b6.m37616x(str4), e11);
                                                cursorQuery.close();
                                            }
                                            if (c1908e8 != null) {
                                                it = c1908e8.m10474p2().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((C2221v7) it.next()).m11276H().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f35744a.mo38001a().m37621o().m38562b("Raw event metadata record is missing. appId", C9227b6.m37616x(str4));
                                        }
                                        cursorQuery.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    c1908e7 = null;
                                }
                            } catch (SQLiteException e13) {
                                e = e13;
                                c1908e7 = null;
                            }
                            if (c1908e8 != null) {
                                it = c1908e8.m10474p2().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((C2221v7) it.next()).m11276H().equals(str2)) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    long jUpdate = m38463u0().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j10)});
                    if (jUpdate != 1) {
                        c9397l7.mo38001a().m37621o().m38563c("Failed to update raw event. appId, updatedRows", C9227b6.m37616x(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e14) {
                    this.f35744a.mo38001a().m37621o().m38563c("Error updating raw event. appId", C9227b6.m37616x(c9255d0.f35104a), e14);
                }
                C9570ve c9570ve = this.f36236b;
                C9219af c9219afM38327K0 = c9570ve.m38327K0();
                C2166s6 c2166s6 = c9523t.f35945d;
                Bundle bundle3 = new Bundle();
                for (C2238w6 c2238w6 : c2166s6.m11168F()) {
                    if (c2238w6.m11365N()) {
                        bundle3.putDouble(c2238w6.m11358G(), c2238w6.m11366O());
                    } else if (c2238w6.m11363L()) {
                        bundle3.putFloat(c2238w6.m11358G(), c2238w6.m11364M());
                    } else if (c2238w6.m11361J()) {
                        bundle3.putLong(c2238w6.m11358G(), c2238w6.m11362K());
                    } else if (c2238w6.m11359H()) {
                        bundle3.putString(c2238w6.m11358G(), c2238w6.m11360I());
                    } else if (c2238w6.m11367P().isEmpty()) {
                        c9219afM38327K0.f35744a.mo38001a().m37621o().m38562b("Unexpected parameter type for parameter", c2238w6);
                    } else {
                        bundle3.putParcelableArray(c2238w6.m11358G(), C9219af.m37580Y(c2238w6.m11367P()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strM11171I = c2166s6.m11171I();
                if (string == null) {
                    string = BuildConfig.FLAVOR;
                }
                C9244c6 c9244c6 = new C9244c6(strM11171I, string, bundle3, c2166s6.m11173K());
                c9397l7 = this.f35744a;
                Bundle bundle4 = c9244c6.f35075d;
                String str5 = c9244c6.f35072a;
                C9304ff c9304ffM37988C = c9397l7.m37988C();
                if (str5.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str6 : bundle.keySet()) {
                        C9570ve c9570ve2 = c9570ve;
                        if (str6.startsWith("gad_")) {
                            bundle2.remove(str6);
                        }
                        c9570ve = c9570ve2;
                    }
                } else {
                    bundle2 = bundle;
                }
                C9570ve c9570ve3 = c9570ve;
                c9304ffM37988C.m37805w(bundle4, bundle2);
                c9255d0 = new C9255d0(this.f35744a, c9244c6.f35073b, str4, c2166s6.m11171I(), c2166s6.m11173K(), c2166s6.m11175M(), bundle4);
                j10 = c9523t.f35942a;
                long j11 = c9523t.f35943b;
                boolean z10 = c9523t.f35944c;
                mo37719h();
                m37847j();
                C9177s.m37507l(c9255d0);
                str3 = c9255d0.f35104a;
                C9177s.m37501f(str3);
                byte[] bArrM11295d = c9570ve3.m38327K0().m37594J(c9255d0).m11295d();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", c9255d0.f35105b);
                contentValues.put("timestamp", Long.valueOf(c9255d0.f35107d));
                contentValues.put("metadata_fingerprint", Long.valueOf(j11));
                contentValues.put("data", bArrM11295d);
                contentValues.put("realtime", Integer.valueOf(z10 ? 1 : 0));
                str4 = str;
            }
            listM38204a = c9539u.m38204a();
            str4 = str;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final List m38422I0(String str, String[] strArr) {
        mo37719h();
        m37847j();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                C9397l7 c9397l7 = this.f35744a;
                c9397l7.m38018w();
                cursorQuery = m38463u0().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        int size = arrayList.size();
                        c9397l7.m38018w();
                        if (size >= 1000) {
                            C9625z5 c9625z5M37621o = c9397l7.mo38001a().m37621o();
                            c9397l7.m38018w();
                            c9625z5M37621o.m38562b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objM38468x = m38468x(cursorQuery, 3);
                        boolean z10 = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j10 = cursorQuery.getLong(6);
                        C9570ve c9570ve = this.f36236b;
                        C9219af c9219afM38327K0 = c9570ve.m38327K0();
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<C9340i0> creator = C9340i0.CREATOR;
                        C9340i0 c9340i0 = (C9340i0) c9219afM38327K0.m37598N(blob, creator);
                        arrayList.add(new C9339i(string, string2, new C9236bf(string3, cursorQuery.getLong(10), objM38468x, string2), cursorQuery.getLong(8), z10, string4, c9340i0, j10, (C9340i0) c9570ve.m38327K0().m37598N(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (C9340i0) c9570ve.m38327K0().m37598N(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("Error querying conditional user property value", e10);
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: J */
    public final C9564v8 m38423J(String str) {
        Throwable th2;
        SQLiteException e10;
        C9177s.m37507l(str);
        mo37719h();
        m37847j();
        ?? RawQuery = {str};
        ?? r10 = 0;
        c9564v8M38220f = null;
        c9564v8M38220f = null;
        C9564v8 c9564v8M38220f = null;
        try {
            try {
                RawQuery = m38463u0().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", RawQuery);
                try {
                    if (RawQuery.moveToFirst()) {
                        c9564v8M38220f = C9564v8.m38220f(RawQuery.getString(0), RawQuery.getInt(1));
                    } else {
                        this.f35744a.mo38001a().m37629w().m38561a("No data found");
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    this.f35744a.mo38001a().m37621o().m38562b("Error querying database.", e10);
                    if (RawQuery != 0) {
                    }
                    if (c9564v8M38220f == null) {
                        return C9564v8.f36018c;
                    }
                    return c9564v8M38220f;
                }
            } catch (Throwable th3) {
                th2 = th3;
                r10 = RawQuery;
                if (r10 != 0) {
                    r10.close();
                }
                throw th2;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            RawQuery = 0;
        } catch (Throwable th4) {
            th2 = th4;
            if (r10 != 0) {
                r10.close();
            }
            throw th2;
        }
        RawQuery.close();
        if (c9564v8M38220f == null) {
            return C9564v8.f36018c;
        }
        return c9564v8M38220f;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0306  */
    /* JADX INFO: renamed from: J0 */
    public final C9329h6 m38424J0(String str) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        Cursor cursor = null;
        try {
            cursorQuery = m38463u0().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        C9570ve c9570ve = this.f36236b;
                        C9329h6 c9329h6 = new C9329h6(c9570ve.m38355g0(), str);
                        C9564v8 c9564v8M38354g = c9570ve.m38354g(str);
                        EnumC9548u8 enumC9548u8 = EnumC9548u8.ANALYTICS_STORAGE;
                        if (c9564v8M38354g.m38232o(enumC9548u8)) {
                            c9329h6.m37920q0(cursorQuery.getString(0));
                        }
                        c9329h6.m37924s0(cursorQuery.getString(1));
                        if (c9570ve.m38354g(str).m38232o(EnumC9548u8.AD_STORAGE)) {
                            c9329h6.m37932w0(cursorQuery.getString(2));
                        }
                        c9329h6.m37897f(cursorQuery.getLong(3));
                        c9329h6.m37850A0(cursorQuery.getLong(4));
                        c9329h6.m37854C0(cursorQuery.getLong(5));
                        c9329h6.m37858E0(cursorQuery.getString(6));
                        c9329h6.m37866I0(cursorQuery.getString(7));
                        c9329h6.m37870K0(cursorQuery.getLong(8));
                        c9329h6.m37887a(cursorQuery.getLong(9));
                        c9329h6.m37895e(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        c9329h6.m37915o(cursorQuery.getLong(11));
                        c9329h6.m37919q(cursorQuery.getLong(12));
                        c9329h6.m37923s(cursorQuery.getLong(13));
                        c9329h6.m37927u(cursorQuery.getLong(14));
                        c9329h6.m37903i(cursorQuery.getLong(15));
                        c9329h6.m37907k(cursorQuery.getLong(16));
                        c9329h6.m37862G0(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        c9329h6.m37936y0(cursorQuery.getString(18));
                        c9329h6.m37935y(cursorQuery.getLong(19));
                        c9329h6.m37931w(cursorQuery.getLong(20));
                        c9329h6.m37875O(cursorQuery.getString(21));
                        c9329h6.m37877Q(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                        c9329h6.m37891c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            c9329h6.m37881U(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (c9570ve.m38354g(str).m38232o(enumC9548u8)) {
                            c9329h6.m37928u0(cursorQuery.getString(28));
                        }
                        c9329h6.m37883W((cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true);
                        c9329h6.m37859F(cursorQuery.getLong(39));
                        c9329h6.m37912m0(cursorQuery.getString(36));
                        c9329h6.m37885Y(cursorQuery.getLong(30));
                        c9329h6.m37888a0(cursorQuery.getLong(31));
                        C2301zf.m11531a();
                        C9397l7 c9397l7 = this.f35744a;
                        if (c9397l7.m38018w().m38036H(str, C9277e5.f35198Q0)) {
                            c9329h6.m37892c0(cursorQuery.getInt(32));
                            c9329h6.m37908k0(cursorQuery.getLong(35));
                        }
                        c9329h6.m37896e0((cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true);
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        c9329h6.m37879S(boolValueOf);
                        c9329h6.m37853C(cursorQuery.getInt(37));
                        c9329h6.m37857E(cursorQuery.getInt(38));
                        c9329h6.m37863H(cursorQuery.isNull(40) ? BuildConfig.FLAVOR : (String) C9177s.m37507l(cursorQuery.getString(40)));
                        if (!cursorQuery.isNull(41)) {
                            c9329h6.m37900g0(Long.valueOf(cursorQuery.getLong(41)));
                        }
                        if (!cursorQuery.isNull(42)) {
                            c9329h6.m37904i0(Long.valueOf(cursorQuery.getLong(42)));
                        }
                        c9329h6.m37867J(cursorQuery.getBlob(43));
                        if (!cursorQuery.isNull(44)) {
                            c9329h6.m37871L(cursorQuery.getInt(44));
                        }
                        c9329h6.m37914n0();
                        if (cursorQuery.moveToNext()) {
                            c9397l7.mo38001a().m37621o().m38562b("Got multiple records for app, expected one. appId", C9227b6.m37616x(str));
                        }
                        cursorQuery.close();
                        return c9329h6;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    this.f35744a.mo38001a().m37621o().m38563c("Error querying app. appId", C9227b6.m37616x(str), e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m38425K(String str, C9569vd c9569vd) {
        mo37719h();
        m37847j();
        C9177s.m37507l(c9569vd);
        C9177s.m37501f(str);
        C9397l7 c9397l7 = this.f35744a;
        long jMo46534a = c9397l7.mo38005e().mo46534a();
        C9260d5 c9260d5 = C9277e5.f35274w0;
        long jLongValue = jMo46534a - ((Long) c9260d5.m37699b(null)).longValue();
        long j10 = c9569vd.f36055g;
        if (j10 < jLongValue || j10 > ((Long) c9260d5.m37699b(null)).longValue() + jMo46534a) {
            c9397l7.mo38001a().m37624r().m38564d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", C9227b6.m37616x(str), Long.valueOf(jMo46534a), Long.valueOf(j10));
        }
        c9397l7.mo38001a().m37629w().m38561a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", c9569vd.f36054f);
        contentValues.put(Payload.SOURCE, Integer.valueOf(c9569vd.f36056h));
        contentValues.put("timestamp_millis", Long.valueOf(j10));
        try {
            if (m38463u0().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            c9397l7.mo38001a().m37621o().m38562b("Failed to insert trigger URI (got -1). appId", C9227b6.m37616x(str));
            return false;
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing trigger URI. appId", C9227b6.m37616x(str), e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m38426K0(C9329h6 c9329h6, boolean z10, boolean z11) {
        C9177s.m37507l(c9329h6);
        mo37719h();
        m37847j();
        String strM37916o0 = c9329h6.m37916o0();
        C9177s.m37507l(strM37916o0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strM37916o0);
        if (z10) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.f36236b.m38354g(strM37916o0).m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", c9329h6.m37918p0());
        }
        contentValues.put("gmp_app_id", c9329h6.m37922r0());
        C9570ve c9570ve = this.f36236b;
        if (c9570ve.m38354g(strM37916o0).m38232o(EnumC9548u8.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", c9329h6.m37930v0());
        }
        contentValues.put("last_bundle_index", Long.valueOf(c9329h6.m37899g()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c9329h6.m37938z0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c9329h6.m37852B0()));
        contentValues.put("app_version", c9329h6.m37856D0());
        contentValues.put("app_store", c9329h6.m37864H0());
        contentValues.put("gmp_version", Long.valueOf(c9329h6.m37868J0()));
        contentValues.put("dev_cert_hash", Long.valueOf(c9329h6.m37872L0()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c9329h6.m37893d()));
        contentValues.put("day", Long.valueOf(c9329h6.m37913n()));
        contentValues.put("daily_public_events_count", Long.valueOf(c9329h6.m37917p()));
        contentValues.put("daily_events_count", Long.valueOf(c9329h6.m37921r()));
        contentValues.put("daily_conversions_count", Long.valueOf(c9329h6.m37925t()));
        contentValues.put("config_fetched_time", Long.valueOf(c9329h6.m37901h()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c9329h6.m37905j()));
        contentValues.put("app_version_int", Long.valueOf(c9329h6.m37860F0()));
        contentValues.put("firebase_instance_id", c9329h6.m37934x0());
        contentValues.put("daily_error_events_count", Long.valueOf(c9329h6.m37933x()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c9329h6.m37929v()));
        contentValues.put("health_monitor_sample", c9329h6.m37937z());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c9329h6.m37876P()));
        contentValues.put("dynamite_version", Long.valueOf(c9329h6.m37889b()));
        if (c9570ve.m38354g(strM37916o0).m38232o(EnumC9548u8.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", c9329h6.m37926t0());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c9329h6.m37882V()));
        contentValues.put("target_os_version", Long.valueOf(c9329h6.m37884X()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(c9329h6.m37886Z()));
        C2301zf.m11531a();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m38018w().m38036H(strM37916o0, C9277e5.f35198Q0)) {
            contentValues.put("ad_services_version", Integer.valueOf(c9329h6.m37890b0()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(c9329h6.m37906j0()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c9329h6.m37894d0()));
        contentValues.put("npa_metadata_value", c9329h6.m37878R());
        contentValues.put("bundle_delivery_index", Long.valueOf(c9329h6.m37861G()));
        contentValues.put("sgtm_preview_key", c9329h6.m37910l0());
        contentValues.put("dma_consent_state", Integer.valueOf(c9329h6.m37851B()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c9329h6.m37855D()));
        contentValues.put("serialized_npa_metadata", c9329h6.m37865I());
        contentValues.put("client_upload_eligibility", Integer.valueOf(c9329h6.m37873M()));
        List listM37880T = c9329h6.m37880T();
        if (listM37880T != null) {
            if (listM37880T.isEmpty()) {
                c9397l7.mo38001a().m37624r().m38562b("Safelisted events should not be an empty list. appId", strM37916o0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listM37880T));
            }
        }
        C2300ze.m11527a();
        if (c9397l7.m38018w().m38036H(null, C9277e5.f35188L0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", c9329h6.m37898f0());
        contentValues.put("unmatched_uwa", c9329h6.m37902h0());
        contentValues.put("ad_campaign_info", c9329h6.m37869K());
        try {
            SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
            if (sQLiteDatabaseM38463u0.update("apps", contentValues, "app_id = ?", new String[]{strM37916o0}) == 0 && sQLiteDatabaseM38463u0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                c9397l7.mo38001a().m37621o().m38562b("Failed to insert/update app (got -1). appId", C9227b6.m37616x(strM37916o0));
            }
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing app. appId", C9227b6.m37616x(strM37916o0), e10);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m38427L(String str, C9564v8 c9564v8) {
        C9177s.m37507l(str);
        C9177s.m37507l(c9564v8);
        mo37719h();
        m37847j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c9564v8.m38230l());
        contentValues.put("consent_source", Integer.valueOf(c9564v8.m38227b()));
        m38431N("consent_settings", "app_id", contentValues);
    }

    /* JADX INFO: renamed from: L0 */
    public final C9507s m38428L0(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        return m38430M0(j10, str, 1L, false, false, z12, false, z14, z15, z16);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX INFO: renamed from: M */
    public final String m38429M(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m38463u0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return BuildConfig.FLAVOR;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th2;
    }

    /* JADX INFO: renamed from: M0 */
    public final C9507s m38430M0(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        String[] strArr = {str};
        C9507s c9507s = new C9507s();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
                cursorQuery = sQLiteDatabaseM38463u0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j10) {
                        c9507s.f35900b = cursorQuery.getLong(1);
                        c9507s.f35899a = cursorQuery.getLong(2);
                        c9507s.f35901c = cursorQuery.getLong(3);
                        c9507s.f35902d = cursorQuery.getLong(4);
                        c9507s.f35903e = cursorQuery.getLong(5);
                        c9507s.f35904f = cursorQuery.getLong(6);
                        c9507s.f35905g = cursorQuery.getLong(7);
                    }
                    if (z10) {
                        c9507s.f35900b += j11;
                    }
                    if (z11) {
                        c9507s.f35899a += j11;
                    }
                    if (z12) {
                        c9507s.f35901c += j11;
                    }
                    if (z13) {
                        c9507s.f35902d += j11;
                    }
                    if (z14) {
                        c9507s.f35903e += j11;
                    }
                    if (z15) {
                        c9507s.f35904f += j11;
                    }
                    if (z16) {
                        c9507s.f35905g += j11;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j10));
                    contentValues.put("daily_public_events_count", Long.valueOf(c9507s.f35899a));
                    contentValues.put("daily_events_count", Long.valueOf(c9507s.f35900b));
                    contentValues.put("daily_conversions_count", Long.valueOf(c9507s.f35901c));
                    contentValues.put("daily_error_events_count", Long.valueOf(c9507s.f35902d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(c9507s.f35903e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(c9507s.f35904f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(c9507s.f35905g));
                    sQLiteDatabaseM38463u0.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    this.f35744a.mo38001a().m37624r().m38562b("Not updating daily counts, app is not known. appId", C9227b6.m37616x(str));
                }
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Error updating daily counts. appId", C9227b6.m37616x(str), e10);
            }
            return c9507s;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m38431N(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                this.f35744a.mo38001a().m37623q().m38562b("Value of the primary key is not set.", C9227b6.m37616x("app_id"));
                return;
            }
            StringBuilder sb2 = new StringBuilder(10);
            sb2.append("app_id");
            sb2.append(" = ?");
            if (sQLiteDatabaseM38463u0.update("consent_settings", contentValues, sb2.toString(), new String[]{asString}) == 0 && sQLiteDatabaseM38463u0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                this.f35744a.mo38001a().m37621o().m38563c("Failed to insert/update table (got -1). key", C9227b6.m37616x("consent_settings"), C9227b6.m37616x("app_id"));
            }
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38564d("Error storing into table. key", C9227b6.m37616x("consent_settings"), C9227b6.m37616x("app_id"), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: N0 */
    public final C9491r m38432N0(String str) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        Cursor cursor = null;
        try {
            cursorQuery = m38463u0().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            this.f35744a.mo38001a().m37621o().m38562b("Got multiple records for app config, expected one. appId", C9227b6.m37616x(str));
                        }
                        if (blob != null) {
                            C9491r c9491r = new C9491r(blob, string, string2);
                            cursorQuery.close();
                            return c9491r;
                        }
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    this.f35744a.mo38001a().m37621o().m38563c("Error querying remote config. appId", C9227b6.m37616x(str), e);
                }
            } catch (Throwable th3) {
                th2 = th3;
                cursor = cursorQuery;
                if (cursor != null) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor != null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX INFO: renamed from: O */
    public final C9272e0 m38433O(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C9177s.m37501f(str2);
        C9177s.m37501f(str3);
        mo37719h();
        m37847j();
        Cursor cursor = null;
        try {
            cursorQuery = m38463u0().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j10 = cursorQuery.getLong(0);
                        long j11 = cursorQuery.getLong(1);
                        long j12 = cursorQuery.getLong(2);
                        long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        C9272e0 c9272e0 = new C9272e0(str2, str3, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            this.f35744a.mo38001a().m37621o().m38562b("Got multiple records for event aggregates, expected one. appId", C9227b6.m37616x(str2));
                        }
                        cursorQuery.close();
                        return c9272e0;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    C9397l7 c9397l7 = this.f35744a;
                    c9397l7.mo38001a().m37621o().m38564d("Error querying events. appId", C9227b6.m37616x(str2), c9397l7.m37989D().m38206a(str3), e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0045  */
    /* JADX INFO: renamed from: O0 */
    public final boolean m38434O0(C1908e7 c1908e7, boolean z10) {
        mo37719h();
        m37847j();
        C9177s.m37507l(c1908e7);
        C9177s.m37501f(c1908e7.m10365F());
        C9177s.m37511p(c1908e7.m10495w2());
        m38462u();
        C9397l7 c9397l7 = this.f35744a;
        long jMo46534a = c9397l7.mo38005e().mo46534a();
        long jM10498x2 = c1908e7.m10498x2();
        c9397l7.m38018w();
        if (jM10498x2 >= jMo46534a - C9406m.m38027q()) {
            long jM10498x3 = c1908e7.m10498x2();
            c9397l7.m38018w();
            if (jM10498x3 > C9406m.m38027q() + jMo46534a) {
                c9397l7.mo38001a().m37624r().m38564d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C9227b6.m37616x(c1908e7.m10365F()), Long.valueOf(jMo46534a), Long.valueOf(c1908e7.m10498x2()));
            }
        } else {
            c9397l7.mo38001a().m37624r().m38564d("Storing bundle outside of the max uploading time span. appId, now, timestamp", C9227b6.m37616x(c1908e7.m10365F()), Long.valueOf(jMo46534a), Long.valueOf(c1908e7.m10498x2()));
        }
        try {
            byte[] bArrM37603V = this.f36236b.m38327K0().m37603V(c1908e7.m11295d());
            C9397l7 c9397l8 = this.f35744a;
            c9397l8.mo38001a().m37629w().m38562b("Saving bundle, size", Integer.valueOf(bArrM37603V.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", c1908e7.m10365F());
            contentValues.put("bundle_end_timestamp", Long.valueOf(c1908e7.m10498x2()));
            contentValues.put("data", bArrM37603V);
            contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
            if (c1908e7.m10378I0()) {
                contentValues.put("retry_count", Integer.valueOf(c1908e7.m10382J0()));
            }
            try {
                if (m38463u0().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                c9397l8.mo38001a().m37621o().m38562b("Failed to insert bundle (got -1). appId", C9227b6.m37616x(c1908e7.m10365F()));
                return false;
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Error storing bundle. appId", C9227b6.m37616x(c1908e7.m10365F()), e10);
                return false;
            }
        } catch (IOException e11) {
            this.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to serialize bundle. appId", C9227b6.m37616x(c1908e7.m10365F()), e11);
            return false;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m38435P(String str, C9272e0 c9272e0) {
        C9177s.m37507l(c9272e0);
        mo37719h();
        m37847j();
        ContentValues contentValues = new ContentValues();
        String str2 = c9272e0.f35150a;
        contentValues.put("app_id", str2);
        contentValues.put("name", c9272e0.f35151b);
        contentValues.put("lifetime_count", Long.valueOf(c9272e0.f35152c));
        contentValues.put("current_bundle_count", Long.valueOf(c9272e0.f35153d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c9272e0.f35155f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c9272e0.f35156g));
        contentValues.put("last_bundled_day", c9272e0.f35157h);
        contentValues.put("last_sampled_complex_event_id", c9272e0.f35158i);
        contentValues.put("last_sampling_rate", c9272e0.f35159j);
        contentValues.put("current_session_count", Long.valueOf(c9272e0.f35154e));
        Boolean bool = c9272e0.f35160k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m38463u0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                this.f35744a.mo38001a().m37621o().m38562b("Failed to insert/update event aggregates (got -1). appId", C9227b6.m37616x(str2));
            }
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing event aggregates. appId", C9227b6.m37616x(c9272e0.f35150a), e10);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m38436Q(String str, String str2) {
        C9177s.m37501f(str2);
        mo37719h();
        m37847j();
        try {
            m38463u0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Error deleting snapshot. appId", C9227b6.m37616x(str2), e10);
        }
    }

    /* JADX INFO: renamed from: R */
    public final C9618ye m38437R(String str, long j10, byte[] bArr, String str2, String str3, int i10, int i11, long j11, long j12, long j13) {
        if (TextUtils.isEmpty(str2)) {
            this.f35744a.mo38001a().m37628v().m38561a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            C2292z6 c2292z6 = (C2292z6) C9219af.m37578W(C1870c7.m10099M(), bArr);
            EnumC9283eb enumC9283ebM37715a = EnumC9283eb.m37715a(i10);
            if (enumC9283ebM37715a != EnumC9283eb.GOOGLE_SIGNAL && enumC9283ebM37715a != EnumC9283eb.GOOGLE_SIGNAL_PENDING && i11 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c2292z6.m11518z().iterator();
                while (it.hasNext()) {
                    C1889d7 c1889d7 = (C1889d7) ((C1908e7) it.next()).m10788q();
                    c1889d7.m10231O0(i11);
                    arrayList.add((C1908e7) c1889d7.m10620v());
                }
                c2292z6.m11514H();
                c2292z6.m11513G(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        this.f35744a.mo38001a().m37621o().m38562b("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            C9602xe c9602xe = new C9602xe();
            c9602xe.m38482b(j10);
            c9602xe.m38483c((C1870c7) c2292z6.m10620v());
            c9602xe.m38484d(str2);
            c9602xe.m38485e(map);
            c9602xe.m38486f(enumC9283ebM37715a);
            c9602xe.m38487g(j11);
            c9602xe.m38488h(j12);
            c9602xe.m38489i(j13);
            c9602xe.m38490j(i11);
            return c9602xe.m38481a();
        } catch (IOException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("Failed to queued MeasurementBatch from upload_queue. appId", str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: S */
    public final String m38438S() {
        C9397l7 c9397l7 = this.f35744a;
        long jMo46534a = c9397l7.mo38005e().mo46534a();
        Locale locale = Locale.US;
        EnumC9283eb enumC9283eb = EnumC9283eb.GOOGLE_SIGNAL;
        Integer numValueOf = Integer.valueOf(enumC9283eb.zza());
        Long lValueOf = Long.valueOf(jMo46534a);
        c9397l7.m38018w();
        Long l10 = (Long) C9277e5.f35203T.m37699b(null);
        l10.longValue();
        String str = String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", numValueOf, lValueOf, l10);
        Integer numValueOf2 = Integer.valueOf(enumC9283eb.zza());
        c9397l7.m38018w();
        String str2 = String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", numValueOf2, lValueOf, Long.valueOf(C9406m.m38027q()));
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + str2.length() + 1);
        sb2.append("(");
        sb2.append(str);
        sb2.append(" OR ");
        sb2.append(str2);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: U */
    public final C9204a0 m38439U(String str) {
        C9177s.m37507l(str);
        mo37719h();
        m37847j();
        return C9204a0.m37551g(m38429M("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, BuildConfig.FLAVOR));
    }

    /* JADX INFO: renamed from: V */
    public final void m38440V(String str, C9204a0 c9204a0) {
        C9177s.m37507l(str);
        C9177s.m37507l(c9204a0);
        mo37719h();
        m37847j();
        C9564v8 c9564v8M38423J = m38423J(str);
        C9564v8 c9564v8 = C9564v8.f36018c;
        if (c9564v8M38423J == c9564v8) {
            m38427L(str, c9564v8);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", c9204a0.m37557e());
        m38431N("consent_settings", "app_id", contentValues);
    }

    /* JADX INFO: renamed from: W */
    public final void m38441W(String str, C9564v8 c9564v8) {
        C9177s.m37507l(str);
        C9177s.m37507l(c9564v8);
        mo37719h();
        m37847j();
        m38427L(str, m38423J(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c9564v8.m38230l());
        m38431N("consent_settings", "app_id", contentValues);
    }

    /* JADX INFO: renamed from: X */
    public final C9564v8 m38442X(String str) {
        C9177s.m37507l(str);
        mo37719h();
        m37847j();
        return C9564v8.m38220f(m38429M("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, BuildConfig.FLAVOR), 100);
    }

    /* JADX INFO: renamed from: Y */
    public final void m38443Y(String str, List list) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        boolean z10;
        C9177s.m37507l(list);
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1829a4 c1829a4 = (C1829a4) ((C1848b4) list.get(i10)).m10788q();
            if (c1829a4.m9956D() != 0) {
                for (int i11 = 0; i11 < c1829a4.m9956D(); i11++) {
                    C1867c4 c1867c4 = (C1867c4) c1829a4.m9957F(i11).m10788q();
                    C1867c4 c1867c5 = (C1867c4) c1867c4.clone();
                    String strM38475b = C9580w8.m38475b(c1867c4.m10097z());
                    if (strM38475b != null) {
                        c1867c5.m10093B(strM38475b);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i12 = 0;
                    while (i12 < c1867c4.m10094C()) {
                        C1924f4 c1924f4M10095D = c1867c4.m10095D(i12);
                        C1867c4 c1867c6 = c1867c4;
                        boolean z11 = z10;
                        String strM37743b = C9300fb.m37743b(c1924f4M10095D.m10533M(), C9596x8.f36142a, C9596x8.f36143b);
                        if (strM37743b != null) {
                            C1905e4 c1905e4 = (C1905e4) c1924f4M10095D.m10788q();
                            c1905e4.m10321z(strM37743b);
                            c1867c5.m10096F(i12, (C1924f4) c1905e4.m10620v());
                            z10 = true;
                        } else {
                            z10 = z11;
                        }
                        i12++;
                        c1867c4 = c1867c6;
                    }
                    if (z10) {
                        c1829a4.m9958G(i11, c1867c5);
                        list.set(i10, (C1848b4) c1829a4.m10620v());
                    }
                }
            }
            if (c1829a4.m9959z() != 0) {
                for (int i13 = 0; i13 < c1829a4.m9959z(); i13++) {
                    C2037l4 c2037l4M9954B = c1829a4.m9954B(i13);
                    String strM37743b2 = C9300fb.m37743b(c2037l4M9954B.m10874H(), C9612y8.f36177a, C9612y8.f36178b);
                    if (strM37743b2 != null) {
                        C2018k4 c2018k4 = (C2018k4) c2037l4M9954B.m10788q();
                        c2018k4.m10731z(strM37743b2);
                        c1829a4.m9955C(i13, c2018k4);
                        list.set(i10, (C1848b4) c1829a4.m10620v());
                    }
                }
            }
        }
        m37847j();
        mo37719h();
        C9177s.m37501f(str);
        C9177s.m37507l(list);
        SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
        sQLiteDatabaseM38463u0.beginTransaction();
        try {
            m37847j();
            mo37719h();
            C9177s.m37501f(str);
            SQLiteDatabase sQLiteDatabaseM38463u1 = m38463u0();
            sQLiteDatabaseM38463u1.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseM38463u1.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1848b4 c1848b4 = (C1848b4) it.next();
                m37847j();
                mo37719h();
                C9177s.m37501f(str);
                C9177s.m37507l(c1848b4);
                if (c1848b4.m10050F()) {
                    int iM10051G = c1848b4.m10051G();
                    Iterator it2 = c1848b4.m10055K().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((C1886d4) it2.next()).m10186F()) {
                                this.f35744a.mo38001a().m37624r().m38563c("Event filter with no ID. Audience definition ignored. appId, audienceId", C9227b6.m37616x(str), Integer.valueOf(iM10051G));
                                break;
                            }
                        } else {
                            Iterator it3 = c1848b4.m10052H().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = c1848b4.m10055K().iterator();
                                    while (true) {
                                        C1848b4 c1848b5 = c1848b4;
                                        String str2 = "app_id";
                                        try {
                                            if (!it4.hasNext()) {
                                                sQLiteDatabase = sQLiteDatabaseM38463u0;
                                                Iterator it5 = c1848b5.m10052H().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        C2037l4 c2037l4 = (C2037l4) it5.next();
                                                        m37847j();
                                                        mo37719h();
                                                        C9177s.m37501f(str);
                                                        C9177s.m37507l(c2037l4);
                                                        if (c2037l4.m10874H().isEmpty()) {
                                                            this.f35744a.mo38001a().m37624r().m38564d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C9227b6.m37616x(str), Integer.valueOf(iM10051G), String.valueOf(c2037l4.m10872F() ? Integer.valueOf(c2037l4.m10873G()) : null));
                                                        } else {
                                                            byte[] bArrM11295d = c2037l4.m11295d();
                                                            ContentValues contentValues = new ContentValues();
                                                            contentValues.put(str2, str);
                                                            String str3 = str2;
                                                            contentValues.put("audience_id", Integer.valueOf(iM10051G));
                                                            contentValues.put("filter_id", c2037l4.m10872F() ? Integer.valueOf(c2037l4.m10873G()) : null);
                                                            Iterator it6 = it5;
                                                            contentValues.put("property_name", c2037l4.m10874H());
                                                            contentValues.put("session_scoped", c2037l4.m10878L() ? Boolean.valueOf(c2037l4.m10879M()) : null);
                                                            contentValues.put("data", bArrM11295d);
                                                            try {
                                                                if (m38463u0().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                    this.f35744a.mo38001a().m37621o().m38562b("Failed to insert property filter (got -1). appId", C9227b6.m37616x(str));
                                                                } else {
                                                                    str2 = str3;
                                                                    it5 = it6;
                                                                }
                                                            } catch (SQLiteException e10) {
                                                                this.f35744a.mo38001a().m37621o().m38563c("Error storing property filter. appId", C9227b6.m37616x(str), e10);
                                                            }
                                                        }
                                                    }
                                                    sQLiteDatabaseM38463u0 = sQLiteDatabase;
                                                    break;
                                                }
                                            }
                                            C1886d4 c1886d4 = (C1886d4) it4.next();
                                            m37847j();
                                            mo37719h();
                                            C9177s.m37501f(str);
                                            C9177s.m37507l(c1886d4);
                                            if (!c1886d4.m10188H().isEmpty()) {
                                                byte[] bArrM11295d2 = c1886d4.m11295d();
                                                sQLiteDatabase = sQLiteDatabaseM38463u0;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iM10051G));
                                                contentValues2.put("filter_id", c1886d4.m10186F() ? Integer.valueOf(c1886d4.m10187G()) : null);
                                                contentValues2.put("event_name", c1886d4.m10188H());
                                                contentValues2.put("session_scoped", c1886d4.m10196P() ? Boolean.valueOf(c1886d4.m10197R()) : null);
                                                contentValues2.put("data", bArrM11295d2);
                                                try {
                                                    if (m38463u0().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.f35744a.mo38001a().m37621o().m38562b("Failed to insert event filter (got -1). appId", C9227b6.m37616x(str));
                                                    }
                                                    c1848b4 = c1848b5;
                                                    sQLiteDatabaseM38463u0 = sQLiteDatabase;
                                                } catch (SQLiteException e11) {
                                                    this.f35744a.mo38001a().m37621o().m38563c("Error storing event filter. appId", C9227b6.m37616x(str), e11);
                                                    m37847j();
                                                    mo37719h();
                                                    C9177s.m37501f(str);
                                                    SQLiteDatabase sQLiteDatabaseM38463u2 = m38463u0();
                                                    sQLiteDatabaseM38463u2.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM10051G)});
                                                    sQLiteDatabaseM38463u2.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM10051G)});
                                                    sQLiteDatabaseM38463u0 = sQLiteDatabase;
                                                    break;
                                                }
                                            } else {
                                                this.f35744a.mo38001a().m37624r().m38564d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C9227b6.m37616x(str), Integer.valueOf(iM10051G), String.valueOf(c1886d4.m10186F() ? Integer.valueOf(c1886d4.m10187G()) : null));
                                                sQLiteDatabase = sQLiteDatabaseM38463u0;
                                            }
                                            m37847j();
                                            mo37719h();
                                            C9177s.m37501f(str);
                                            SQLiteDatabase sQLiteDatabaseM38463u3 = m38463u0();
                                            sQLiteDatabaseM38463u3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM10051G)});
                                            sQLiteDatabaseM38463u3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM10051G)});
                                            sQLiteDatabaseM38463u0 = sQLiteDatabase;
                                            break;
                                            break;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    }
                                }
                                if (!((C2037l4) it3.next()).m10872F()) {
                                    this.f35744a.mo38001a().m37624r().m38563c("Property filter with no ID. Audience definition ignored. appId, audienceId", C9227b6.m37616x(str), Integer.valueOf(iM10051G));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.f35744a.mo38001a().m37624r().m38562b("Audience with no ID. appId", C9227b6.m37616x(str));
                }
            }
            sQLiteDatabase = sQLiteDatabaseM38463u0;
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                C1848b4 c1848b6 = (C1848b4) it7.next();
                arrayList.add(c1848b6.m10050F() ? Integer.valueOf(c1848b6.m10051G()) : null);
            }
            C9177s.m37501f(str);
            m37847j();
            mo37719h();
            SQLiteDatabase sQLiteDatabaseM38463u4 = m38463u0();
            try {
                long jM38453p0 = m38453p0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int i14 = 0;
                int iMax = Math.max(0, Math.min(2000, this.f35744a.m38018w().m38033E(str, C9277e5.f35207V)));
                if (jM38453p0 > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        if (i14 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb2.append("(");
                            sb2.append(strJoin);
                            sb2.append(")");
                            String string = sb2.toString();
                            StringBuilder sb3 = new StringBuilder(string.length() + 140);
                            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb3.append(string);
                            sb3.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseM38463u4.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i14);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i14++;
                    }
                }
            } catch (SQLiteException e12) {
                this.f35744a.mo38001a().m37621o().m38563c("Database error querying filters. appId", C9227b6.m37616x(str), e12);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = sQLiteDatabaseM38463u0;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final C9272e0 m38444Z(String str, C2166s6 c2166s6, String str2) throws Throwable {
        C9272e0 c9272e0M38433O = m38433O("events", str, c2166s6.m11171I());
        if (c9272e0M38433O == null) {
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37624r().m38563c("Event aggregate wasn't created during raw event logging. appId, event", C9227b6.m37616x(str), c9397l7.m37989D().m38206a(str2));
            return new C9272e0(str, c2166s6.m11171I(), 1L, 1L, 1L, c2166s6.m11173K(), 0L, null, null, null, null);
        }
        long j10 = c9272e0M38433O.f35154e + 1;
        long j11 = c9272e0M38433O.f35153d + 1;
        return new C9272e0(c9272e0M38433O.f35150a, c9272e0M38433O.f35151b, c9272e0M38433O.f35152c + 1, j11, j10, c9272e0M38433O.f35155f, c9272e0M38433O.f35156g, c9272e0M38433O.f35157h, c9272e0M38433O.f35158i, c9272e0M38433O.f35159j, c9272e0M38433O.f35160k);
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m38445a0() {
        C9397l7 c9397l7 = this.f35744a;
        Context contextMo38004d = c9397l7.mo38004d();
        c9397l7.m38018w();
        return contextMo38004d.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ long m38446b0(String str, String[] strArr, long j10) {
        return m38455q0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", strArr, -1L);
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final long m38447m(String str, C1870c7 c1870c7, String str2, Map map, EnumC9283eb enumC9283eb, Long l10) {
        int iDelete;
        mo37719h();
        m37847j();
        C9177s.m37507l(c1870c7);
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        if (m38445a0()) {
            C9570ve c9570ve = this.f36236b;
            long jM38061a = c9570ve.m38329L0().f35003f.m38061a();
            C9397l7 c9397l7 = this.f35744a;
            long jMo46535b = c9397l7.mo38005e().mo46535b();
            long jAbs = Math.abs(jMo46535b - jM38061a);
            c9397l7.m38018w();
            if (jAbs > C9406m.m38028r()) {
                c9570ve.m38329L0().f35003f.m38062b(jMo46535b);
                mo37719h();
                m37847j();
                if (m38445a0() && (iDelete = m38463u0().delete("upload_queue", m38438S(), new String[0])) > 0) {
                    c9397l7.mo38001a().m37629w().m38562b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                }
                C9177s.m37501f(str);
                mo37719h();
                m37847j();
                try {
                    int iM38033E = c9397l7.m38018w().m38033E(str, C9277e5.f35165A);
                    if (iM38033E > 0) {
                        m38463u0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM38033E)});
                    }
                } catch (SQLiteException e10) {
                    this.f35744a.mo38001a().m37621o().m38563c("Error deleting over the limit queued batches. appId", C9227b6.m37616x(str), e10);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb2.append(str3);
            sb2.append("=");
            sb2.append(str4);
            arrayList.add(sb2.toString());
        }
        byte[] bArrM11295d = c1870c7.m11295d();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrM11295d);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", String.join("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(enumC9283eb.zza()));
        C9397l7 c9397l8 = this.f35744a;
        contentValues.put("creation_timestamp", Long.valueOf(c9397l8.mo38005e().mo46534a()));
        contentValues.put("retry_count", (Integer) 0);
        if (l10 != null) {
            contentValues.put("associated_row_id", l10);
        }
        try {
            long jInsert = m38463u0().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            c9397l8.mo38001a().m37621o().m38562b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return -1L;
        } catch (SQLiteException e11) {
            this.f35744a.mo38001a().m37621o().m38563c("Error storing MeasurementBatch to upload_queue. appId", str, e11);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ C9553ud m38448m0() {
        return this.f36106e;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX INFO: renamed from: n */
    public final C9618ye m38449n(long j10) throws Throwable {
        Cursor cursorQuery;
        mo37719h();
        m37847j();
        Cursor cursor = null;
        try {
            cursorQuery = m38463u0().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j10)}, null, null, null, "1");
            try {
                if (cursorQuery.moveToFirst()) {
                    C9618ye c9618yeM38437R = m38437R((String) C9177s.m37507l(cursorQuery.getString(1)), j10, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                    cursorQuery.close();
                    return c9618yeM38437R;
                }
            } catch (SQLiteException e10) {
                e = e10;
                try {
                    this.f35744a.mo38001a().m37621o().m38563c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j10), e);
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x024e  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5 A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010a A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0124 A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0151 A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TRY_ENTER, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x0167 A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x019b A[Catch: all -> 0x0078, SQLiteException -> 0x007a, TryCatch #1 {SQLiteException -> 0x007a, blocks: (B:19:0x0070, B:45:0x00ce, B:47:0x00f5, B:48:0x010a, B:49:0x010e, B:50:0x011e, B:52:0x0124, B:53:0x0137, B:56:0x0151, B:68:0x0178, B:71:0x0180, B:77:0x01a0, B:61:0x0167, B:75:0x0192, B:76:0x019b, B:98:0x0221), top: B:112:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd A[Catch: all -> 0x01ed, SQLiteException -> 0x01ef, LOOP:0: B:80:0x01bd->B:127:?, LOOP_START, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x01ef, blocks: (B:78:0x01b7, B:80:0x01bd, B:81:0x01c6, B:83:0x01d1, B:92:0x0206, B:91:0x01f2, B:95:0x020d), top: B:120:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0206 A[Catch: all -> 0x01ed, SQLiteException -> 0x01ef, TryCatch #6 {SQLiteException -> 0x01ef, blocks: (B:78:0x01b7, B:80:0x01bd, B:81:0x01c6, B:83:0x01d1, B:92:0x0206, B:91:0x01f2, B:95:0x020d), top: B:120:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x020d A[Catch: all -> 0x01ed, SQLiteException -> 0x01ef, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x01ef, blocks: (B:78:0x01b7, B:80:0x01bd, B:81:0x01c6, B:83:0x01d1, B:92:0x0206, B:91:0x01f2, B:95:0x020d), top: B:120:0x01b7 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: n0 */
    public final void m38450n0(String str, long j10, long j11, C9506re c9506re) throws Throwable {
        ?? r10;
        ?? r11;
        Cursor cursorRawQuery;
        String[] strArr;
        String string;
        ?? r12;
        C9397l7 c9397l7;
        String str2;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        long j12;
        C2148r6 c2148r6;
        long jM38455q0;
        long j13;
        String string2;
        C9177s.m37507l(c9506re);
        mo37719h();
        m37847j();
        ?? r13 = 0;
        cursorQuery = null;
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
                ?? IsEmpty = TextUtils.isEmpty(str);
                String str3 = BuildConfig.FLAVOR;
                try {
                    if (IsEmpty != 0) {
                        String[] strArr5 = j11 != -1 ? new String[]{String.valueOf(j11), String.valueOf(j10)} : new String[]{String.valueOf(j10)};
                        if (j11 != -1) {
                            str3 = "rowid <= ? and ";
                        }
                        StringBuilder sb2 = new StringBuilder(str3.length() + 148);
                        sb2.append("select app_id, metadata_fingerprint from raw_events where ");
                        sb2.append(str3);
                        sb2.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery(sb2.toString(), strArr5);
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                string2 = cursorRawQuery.getString(0);
                                try {
                                    string = cursorRawQuery.getString(1);
                                    cursorRawQuery.close();
                                    r12 = string2;
                                    cursorRawQuery = sQLiteDatabaseM38463u0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r12, string}, null, null, "rowid", "2");
                                    if (cursorRawQuery.moveToFirst()) {
                                        try {
                                            C1908e7 c1908e7 = (C1908e7) ((C1889d7) C9219af.m37578W(C1908e7.m10348m0(), cursorRawQuery.getBlob(0))).m10620v();
                                            if (cursorRawQuery.moveToNext()) {
                                                this.f35744a.mo38001a().m37624r().m38562b("Get multiple raw event metadata records, expected one. appId", C9227b6.m37616x(r12));
                                            }
                                            cursorRawQuery.close();
                                            C9177s.m37507l(c1908e7);
                                            c9506re.f35894a = c1908e7;
                                            c9397l7 = this.f35744a;
                                            str2 = "app_id = ? and metadata_fingerprint = ?";
                                            if (c9397l7.m38018w().m38036H(null, C9277e5.f35252l1)) {
                                                jM38455q0 = m38455q0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r12, string}, -1L);
                                                if (j11 == -1) {
                                                    j13 = j11;
                                                } else if (jM38455q0 != -1) {
                                                    j13 = -1;
                                                } else {
                                                    strArr2 = new String[]{r12, string};
                                                    strArr4 = strArr2;
                                                }
                                                if (j13 == -1 && jM38455q0 != -1) {
                                                    jM38455q0 = Math.min(j13, jM38455q0);
                                                } else if (j13 != -1) {
                                                    jM38455q0 = j13;
                                                }
                                                strArr3 = new String[]{r12, string, String.valueOf(jM38455q0)};
                                                strArr4 = strArr3;
                                                str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                            } else if (j11 != -1) {
                                                strArr3 = new String[]{r12, string, String.valueOf(j11)};
                                                strArr4 = strArr3;
                                                str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                            } else {
                                                strArr2 = new String[]{r12, string};
                                                strArr4 = strArr2;
                                            }
                                            cursorQuery = sQLiteDatabaseM38463u0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr4, null, null, "rowid", null);
                                            try {
                                                if (cursorQuery.moveToFirst()) {
                                                    do {
                                                        j12 = cursorQuery.getLong(0);
                                                        try {
                                                            c2148r6 = (C2148r6) C9219af.m37578W(C2166s6.m11165P(), cursorQuery.getBlob(3));
                                                            c2148r6.m11143R(cursorQuery.getString(1));
                                                            c2148r6.m11146V(cursorQuery.getLong(2));
                                                            if (!c9506re.m38171a(j12, (C2166s6) c2148r6.m10620v())) {
                                                                break;
                                                            }
                                                        } catch (IOException e10) {
                                                            this.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to merge raw event. appId", C9227b6.m37616x(r12), e10);
                                                        }
                                                    } while (cursorQuery.moveToNext());
                                                } else {
                                                    c9397l7.mo38001a().m37624r().m38562b("Raw event data disappeared while in transaction. appId", C9227b6.m37616x(r12));
                                                }
                                            } catch (SQLiteException e11) {
                                                e = e11;
                                                r11 = r12;
                                                this.f35744a.mo38001a().m37621o().m38563c("Data loss. Error selecting raw event. appId", C9227b6.m37616x(r11), e);
                                            }
                                            cursorRawQuery = cursorQuery;
                                        } catch (IOException e12) {
                                            this.f35744a.mo38001a().m37621o().m38563c("Data loss. Failed to merge raw event metadata. appId", C9227b6.m37616x(r12), e12);
                                        }
                                    } else {
                                        this.f35744a.mo38001a().m37621o().m38562b("Raw event metadata record is missing. appId", C9227b6.m37616x(r12));
                                    }
                                } catch (SQLiteException e13) {
                                    e = e13;
                                    cursorQuery = cursorRawQuery;
                                    r11 = string2;
                                    this.f35744a.mo38001a().m37621o().m38563c("Data loss. Error selecting raw event. appId", C9227b6.m37616x(r11), e);
                                    cursorRawQuery = cursorQuery;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                }
                            }
                        } catch (SQLiteException e14) {
                            e = e14;
                            string2 = str;
                        }
                    } else {
                        try {
                            if (j11 != -1) {
                                String str4 = str;
                                strArr = new String[]{str4, String.valueOf(j11)};
                                IsEmpty = str4;
                            } else {
                                String str5 = str;
                                strArr = new String[]{str5};
                                IsEmpty = str5;
                            }
                            if (j11 != -1) {
                                str3 = " and rowid <= ?";
                            }
                            StringBuilder sb3 = new StringBuilder(str3.length() + 84);
                            sb3.append("select metadata_fingerprint from raw_events where app_id = ?");
                            sb3.append(str3);
                            sb3.append(" order by rowid limit 1;");
                            cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery(sb3.toString(), strArr);
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    string = cursorRawQuery.getString(0);
                                    cursorRawQuery.close();
                                    r12 = IsEmpty;
                                    cursorRawQuery = sQLiteDatabaseM38463u0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r12, string}, null, null, "rowid", "2");
                                    if (cursorRawQuery.moveToFirst()) {
                                        this.f35744a.mo38001a().m37621o().m38562b("Raw event metadata record is missing. appId", C9227b6.m37616x(r12));
                                    } else {
                                        C1908e7 c1908e8 = (C1908e7) ((C1889d7) C9219af.m37578W(C1908e7.m10348m0(), cursorRawQuery.getBlob(0))).m10620v();
                                        if (cursorRawQuery.moveToNext()) {
                                            this.f35744a.mo38001a().m37624r().m38562b("Get multiple raw event metadata records, expected one. appId", C9227b6.m37616x(r12));
                                        }
                                        cursorRawQuery.close();
                                        C9177s.m37507l(c1908e8);
                                        c9506re.f35894a = c1908e8;
                                        c9397l7 = this.f35744a;
                                        str2 = "app_id = ? and metadata_fingerprint = ?";
                                        if (c9397l7.m38018w().m38036H(null, C9277e5.f35252l1)) {
                                            jM38455q0 = m38455q0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r12, string}, -1L);
                                            if (j11 == -1) {
                                                j13 = j11;
                                            } else if (jM38455q0 != -1) {
                                                j13 = -1;
                                            } else {
                                                strArr2 = new String[]{r12, string};
                                                strArr4 = strArr2;
                                            }
                                            if (j13 == -1) {
                                                if (j13 != -1) {
                                                    jM38455q0 = j13;
                                                }
                                            } else if (j13 != -1) {
                                                jM38455q0 = j13;
                                            }
                                            strArr3 = new String[]{r12, string, String.valueOf(jM38455q0)};
                                            strArr4 = strArr3;
                                            str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        } else if (j11 != -1) {
                                            strArr3 = new String[]{r12, string, String.valueOf(j11)};
                                            strArr4 = strArr3;
                                            str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        } else {
                                            strArr2 = new String[]{r12, string};
                                            strArr4 = strArr2;
                                        }
                                        cursorQuery = sQLiteDatabaseM38463u0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr4, null, null, "rowid", null);
                                        if (cursorQuery.moveToFirst()) {
                                            do {
                                                j12 = cursorQuery.getLong(0);
                                                c2148r6 = (C2148r6) C9219af.m37578W(C2166s6.m11165P(), cursorQuery.getBlob(3));
                                                c2148r6.m11143R(cursorQuery.getString(1));
                                                c2148r6.m11146V(cursorQuery.getLong(2));
                                                if (!c9506re.m38171a(j12, (C2166s6) c2148r6.m10620v())) {
                                                    break;
                                                    break;
                                                }
                                            } while (cursorQuery.moveToNext());
                                        } else {
                                            c9397l7.mo38001a().m37624r().m38562b("Raw event data disappeared while in transaction. appId", C9227b6.m37616x(r12));
                                        }
                                        cursorRawQuery = cursorQuery;
                                    }
                                }
                            } catch (SQLiteException e15) {
                                e = e15;
                                cursorQuery = cursorRawQuery;
                                r10 = IsEmpty;
                                r11 = r10;
                                this.f35744a.mo38001a().m37621o().m38563c("Data loss. Error selecting raw event. appId", C9227b6.m37616x(r11), e);
                                cursorRawQuery = cursorQuery;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        } catch (SQLiteException e16) {
                            e = e16;
                            r10 = IsEmpty;
                        }
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r13 = "select metadata_fingerprint from raw_events where app_id = ?";
                    if (r13 != 0) {
                        r13.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e17) {
                e = e17;
                r10 = str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    /* JADX INFO: renamed from: o */
    public final List m38451o(String str, C9252ce c9252ce, int i10) {
        List arrayList;
        C9177s.m37501f(str);
        mo37719h();
        m37847j();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
            String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
            String strM38393T = m38393T(c9252ce.f35101f);
            String strM38438S = m38438S();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM38393T).length() + 17 + strM38438S.length());
            sb2.append("app_id=?");
            sb2.append(strM38393T);
            sb2.append(" AND NOT ");
            sb2.append(strM38438S);
            cursorQuery = sQLiteDatabaseM38463u0.query("upload_queue", strArr, sb2.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i10 > 0 ? String.valueOf(i10) : null);
            arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                C9618ye c9618yeM38437R = m38437R(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (c9618yeM38437R != null) {
                    arrayList.add(c9618yeM38437R);
                }
            }
        } catch (SQLiteException e10) {
            try {
                this.f35744a.mo38001a().m37621o().m38563c("Error to querying MeasurementBatch from upload_queue. appId", str, e10);
                arrayList = Collections.EMPTY_LIST;
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m38452p(String str) {
        EnumC9283eb[] enumC9283ebArr = {EnumC9283eb.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(enumC9283ebArr[0].zza()));
        String strM38393T = m38393T(arrayList);
        String strM38438S = m38438S();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM38393T).length() + 61 + strM38438S.length());
        sb2.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb2.append(strM38393T);
        sb2.append(" AND NOT ");
        sb2.append(strM38438S);
        return m38453p0(sb2.toString(), new String[]{str}) != 0;
    }

    /* JADX INFO: renamed from: p0 */
    public final long m38453p0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m38463u0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m38454q(Long l10) {
        mo37719h();
        m37847j();
        C9177s.m37507l(l10);
        try {
            if (m38463u0().delete("upload_queue", "rowid=?", new String[]{l10.toString()}) != 1) {
                this.f35744a.mo38001a().m37624r().m38561a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to delete a MeasurementBatch in a upload_queue table", e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final long m38455q0(String str, String[] strArr, long j10) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m38463u0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j10 = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX INFO: renamed from: r */
    public final String m38456r() throws Throwable {
        SQLiteException e10;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseM38463u0.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    this.f35744a.mo38001a().m37621o().m38562b("Database error getting next bundle app id", e10);
                }
            } catch (Throwable th2) {
                r10 = sQLiteDatabaseM38463u0;
                th = th2;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m38457r0() {
        m37847j();
        m38463u0().beginTransaction();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m38458s() {
        return m38453p0("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m38459s0() {
        m37847j();
        m38463u0().setTransactionSuccessful();
    }

    /* JADX INFO: renamed from: t */
    public final void m38460t(long j10) {
        mo37719h();
        m37847j();
        try {
            if (m38463u0().delete("queue", "rowid=?", new String[]{String.valueOf(j10)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to delete a bundle in a queue table", e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m38461t0() {
        m37847j();
        m38463u0().endTransaction();
    }

    /* JADX INFO: renamed from: u */
    public final void m38462u() {
        mo37719h();
        m37847j();
        if (m38445a0()) {
            C9570ve c9570ve = this.f36236b;
            long jM38061a = c9570ve.m38329L0().f35002e.m38061a();
            C9397l7 c9397l7 = this.f35744a;
            long jMo46535b = c9397l7.mo38005e().mo46535b();
            long jAbs = Math.abs(jMo46535b - jM38061a);
            c9397l7.m38018w();
            if (jAbs > C9406m.m38028r()) {
                c9570ve.m38329L0().f35002e.m38062b(jMo46535b);
                mo37719h();
                m37847j();
                if (m38445a0()) {
                    SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
                    String strValueOf = String.valueOf(c9397l7.mo38005e().mo46534a());
                    c9397l7.m38018w();
                    int iDelete = sQLiteDatabaseM38463u0.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(C9406m.m38027q())});
                    if (iDelete > 0) {
                        c9397l7.mo38001a().m37629w().m38562b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final SQLiteDatabase m38463u0() {
        mo37719h();
        try {
            return this.f36105d.getWritableDatabase();
        } catch (SQLiteException e10) {
            this.f35744a.mo38001a().m37624r().m38562b("Error opening database", e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m38464v(List list) {
        mo37719h();
        m37847j();
        C9177s.m37507l(list);
        C9177s.m37509n(list.size());
        if (m38445a0()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb2.append("(");
            sb2.append(strJoin);
            sb2.append(")");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder(string.length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(string);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m38453p0(sb3.toString(), null) > 0) {
                this.f35744a.mo38001a().m37624r().m38561a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
                StringBuilder sb4 = new StringBuilder(string.length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(string);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseM38463u0.execSQL(sb4.toString());
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("Error incrementing retry count. error", e10);
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final C9272e0 m38465v0(String str, String str2) {
        return m38433O("events", str, str2);
    }

    /* JADX INFO: renamed from: w */
    public final void m38466w(Long l10) {
        mo37719h();
        m37847j();
        C9177s.m37507l(l10);
        if (m38445a0()) {
            StringBuilder sb2 = new StringBuilder(l10.toString().length() + 86);
            sb2.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb2.append(l10);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m38453p0(sb2.toString(), null) > 0) {
                this.f35744a.mo38001a().m37624r().m38561a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
                long jMo46534a = this.f35744a.mo38005e().mo46534a();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jMo46534a).length() + 60);
                sb3.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb3.append(jMo46534a);
                String string = sb3.toString();
                StringBuilder sb4 = new StringBuilder(string.length() + 34 + l10.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(string);
                sb4.append(" WHERE rowid = ");
                sb4.append(l10);
                sb4.append(" AND retry_count < 2147483647");
                sQLiteDatabaseM38463u0.execSQL(sb4.toString());
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("Error incrementing retry count. error", e10);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m38467w0(C9272e0 c9272e0) {
        m38435P("events", c9272e0);
    }

    /* JADX INFO: renamed from: x */
    public final Object m38468x(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            this.f35744a.mo38001a().m37621o().m38561a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type != 4) {
            this.f35744a.mo38001a().m37621o().m38562b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f35744a.mo38001a().m37621o().m38561a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m38469x0(String str) {
        C9272e0 c9272e0M38433O;
        m38436Q("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m38463u0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (c9272e0M38433O = m38433O("events", str, string)) != null) {
                            m38435P("events_snapshot", c9272e0M38433O);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                this.f35744a.mo38001a().m37621o().m38563c("Error creating snapshot. appId", C9227b6.m37616x(str), e10);
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final long m38470y() {
        return m38455q0("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    /* JADX INFO: renamed from: y0 */
    public final void m38471y0(String str) throws Throwable {
        boolean z10;
        C9272e0 c9272e0M38433O;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        C9272e0 c9272e0M38433O2 = m38433O("events", str, "_f");
        C9272e0 c9272e0M38433O3 = m38433O("events", str, "_v");
        m38436Q("events", str);
        Cursor cursorQuery = null;
        boolean z11 = false;
        try {
            cursorQuery = m38463u0().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z12 = false;
                z10 = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z12 = true;
                            } else if ("_v".equals(string)) {
                                z10 = true;
                            }
                        }
                        if (string != null && (c9272e0M38433O = m38433O("events_snapshot", str, string)) != null) {
                            m38435P("events", c9272e0M38433O);
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        z11 = z12;
                        try {
                            this.f35744a.mo38001a().m37621o().m38563c("Error querying snapshot. appId", C9227b6.m37616x(str), e);
                            z12 = z11;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z11 && c9272e0M38433O2 != null) {
                                m38435P("events", c9272e0M38433O2);
                            } else if (!z10 && c9272e0M38433O3 != null) {
                                m38435P("events", c9272e0M38433O3);
                            }
                            m38436Q("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = z12;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z11) {
                            if (!z10) {
                                m38435P("events", c9272e0M38433O3);
                            }
                        } else if (!z10) {
                            m38435P("events", c9272e0M38433O3);
                        }
                        m38436Q("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z12 && c9272e0M38433O2 != null) {
                    m38435P("events", c9272e0M38433O2);
                } else if (!z10 && c9272e0M38433O3 != null) {
                    m38435P("events", c9272e0M38433O3);
                }
            } else {
                cursorQuery.close();
                if (c9272e0M38433O2 != null) {
                    m38435P("events", c9272e0M38433O2);
                } else if (c9272e0M38433O3 != null) {
                    m38435P("events", c9272e0M38433O3);
                }
            }
        } catch (SQLiteException e11) {
            e = e11;
            z10 = false;
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
        m38436Q("events_snapshot", str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009a A[Catch: all -> 0x0074, SQLiteException -> 0x00ae, TryCatch #0 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x0079, B:17:0x009a, B:20:0x00b0, B:23:0x00b8), top: B:29:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b0 A[Catch: all -> 0x0074, SQLiteException -> 0x00ae, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x0079, B:17:0x009a, B:20:0x00b0, B:23:0x00b8), top: B:29:0x001b }] */
    /* JADX INFO: renamed from: z */
    public final long m38472z(String str, String str2) {
        SQLiteException e10;
        long jM38455q0;
        long j10;
        ContentValues contentValues;
        C9177s.m37501f(str);
        C9177s.m37501f("first_open_count");
        mo37719h();
        m37847j();
        SQLiteDatabase sQLiteDatabaseM38463u0 = m38463u0();
        sQLiteDatabaseM38463u0.beginTransaction();
        try {
            try {
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("select ");
                sb2.append("first_open_count");
                sb2.append(" from app2 where app_id=?");
                j10 = -1;
                jM38455q0 = m38455q0(sb2.toString(), new String[]{str}, -1L);
                if (jM38455q0 == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseM38463u0.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        this.f35744a.mo38001a().m37621o().m38563c("Failed to insert column (got -1). appId", C9227b6.m37616x(str), "first_open_count");
                    } else {
                        jM38455q0 = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jM38455q0));
                            if (sQLiteDatabaseM38463u0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                this.f35744a.mo38001a().m37621o().m38563c("Failed to update column (got 0). appId", C9227b6.m37616x(str), "first_open_count");
                            } else {
                                sQLiteDatabaseM38463u0.setTransactionSuccessful();
                                j10 = jM38455q0;
                            }
                        } catch (SQLiteException e11) {
                            e10 = e11;
                            this.f35744a.mo38001a().m37621o().m38564d("Error inserting column. appId", C9227b6.m37616x(str), "first_open_count", e10);
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jM38455q0));
                    if (sQLiteDatabaseM38463u0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        this.f35744a.mo38001a().m37621o().m38563c("Failed to update column (got 0). appId", C9227b6.m37616x(str), "first_open_count");
                    } else {
                        sQLiteDatabaseM38463u0.setTransactionSuccessful();
                        j10 = jM38455q0;
                    }
                }
            } finally {
                sQLiteDatabaseM38463u0.endTransaction();
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            jM38455q0 = 0;
        }
        return j10;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m38473z0(String str, String str2) {
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        mo37719h();
        m37847j();
        try {
            m38463u0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C9397l7 c9397l7 = this.f35744a;
            c9397l7.mo38001a().m37621o().m38564d("Error deleting user property. appId", C9227b6.m37616x(str), c9397l7.m37989D().m38208c(str2), e10);
        }
    }
}
