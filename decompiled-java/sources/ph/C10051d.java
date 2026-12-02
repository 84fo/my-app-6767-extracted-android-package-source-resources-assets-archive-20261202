package ph;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: renamed from: ph.d */
/* JADX INFO: loaded from: classes2.dex */
public class C10051d {

    /* JADX INFO: renamed from: a */
    public final String[] f37811a;

    /* JADX INFO: renamed from: b */
    public String f37812b;

    public C10051d(Context context) {
        this(context.getPackageName() + context.getString(C10049b.f37799a));
    }

    /* JADX INFO: renamed from: a */
    public C10050c m40136a(Context context) {
        C10050c c10050c;
        Cursor cursorM40137b = m40137b(context, EnumC10048a.GetConfig.m40115b(this.f37812b));
        if (cursorM40137b == null || !cursorM40137b.moveToFirst()) {
            c10050c = null;
        } else {
            c10050c = new C10050c(cursorM40137b.getString(cursorM40137b.getColumnIndex("channel_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("default_channel_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("base_url_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("default_base_url_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("settings_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("user_agent_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("default_user_agent_param")), cursorM40137b.getString(cursorM40137b.getColumnIndex("dev_rpc_ip_port_override")), cursorM40137b.getString(cursorM40137b.getColumnIndex("dev_branch")), cursorM40137b.getString(cursorM40137b.getColumnIndex("dev_commit")));
            int columnIndex = cursorM40137b.getColumnIndex("browser_tracker_id");
            if (columnIndex >= 0) {
                c10050c.m40130n(cursorM40137b.getString(columnIndex));
            }
        }
        if (cursorM40137b != null) {
            cursorM40137b.close();
        }
        return c10050c;
    }

    /* JADX INFO: renamed from: b */
    public final Cursor m40137b(Context context, Uri uri) {
        try {
            return context.getContentResolver().query(uri, this.f37811a, null, null, null);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public C10051d(String str) {
        this.f37811a = new String[]{"PROJECTION_NONE"};
        this.f37812b = str;
    }
}
