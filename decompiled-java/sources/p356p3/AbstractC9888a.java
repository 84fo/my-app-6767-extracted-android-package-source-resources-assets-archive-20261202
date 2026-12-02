package p356p3;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: renamed from: p3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9888a extends BaseAdapter implements Filterable, C9889b.a {

    /* JADX INFO: renamed from: a */
    public boolean f37164a;

    /* JADX INFO: renamed from: b */
    public boolean f37165b;

    /* JADX INFO: renamed from: c */
    public Cursor f37166c;

    /* JADX INFO: renamed from: d */
    public Context f37167d;

    /* JADX INFO: renamed from: e */
    public int f37168e;

    /* JADX INFO: renamed from: f */
    public a f37169f;

    /* JADX INFO: renamed from: g */
    public DataSetObserver f37170g;

    /* JADX INFO: renamed from: h */
    public C9889b f37171h;

    /* JADX INFO: renamed from: p3.a$a */
    public class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            AbstractC9888a.this.m39466h();
        }
    }

    /* JADX INFO: renamed from: p3.a$b */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC9888a abstractC9888a = AbstractC9888a.this;
            abstractC9888a.f37164a = true;
            abstractC9888a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC9888a abstractC9888a = AbstractC9888a.this;
            abstractC9888a.f37164a = false;
            abstractC9888a.notifyDataSetInvalidated();
        }
    }

    public AbstractC9888a(Context context, Cursor cursor, boolean z10) {
        m39463e(context, cursor, z10 ? 1 : 2);
    }

    @Override // p356p3.C9889b.a
    /* JADX INFO: renamed from: a */
    public void mo39460a(Cursor cursor) {
        Cursor cursorM39467i = m39467i(cursor);
        if (cursorM39467i != null) {
            cursorM39467i.close();
        }
    }

    @Override // p356p3.C9889b.a
    /* JADX INFO: renamed from: c */
    public Cursor mo39461c() {
        return this.f37166c;
    }

    @Override // p356p3.C9889b.a
    public abstract CharSequence convertToString(Cursor cursor);

    /* JADX INFO: renamed from: d */
    public abstract void mo39462d(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: e */
    public void m39463e(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f37165b = true;
        } else {
            this.f37165b = false;
        }
        boolean z10 = cursor != null;
        this.f37166c = cursor;
        this.f37164a = z10;
        this.f37167d = context;
        this.f37168e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f37169f = new a();
            this.f37170g = new b();
        } else {
            this.f37169f = null;
            this.f37170g = null;
        }
        if (z10) {
            a aVar = this.f37169f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f37170g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract View mo39464f(Context context, Cursor cursor, ViewGroup viewGroup);

    /* JADX INFO: renamed from: g */
    public abstract View mo39465g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f37164a || (cursor = this.f37166c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f37164a) {
            return null;
        }
        this.f37166c.moveToPosition(i10);
        if (view == null) {
            view = mo39464f(this.f37167d, this.f37166c, viewGroup);
        }
        mo39462d(view, this.f37167d, this.f37166c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f37171h == null) {
            this.f37171h = new C9889b(this);
        }
        return this.f37171h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f37164a || (cursor = this.f37166c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f37166c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f37164a && (cursor = this.f37166c) != null && cursor.moveToPosition(i10)) {
            return this.f37166c.getLong(this.f37168e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f37164a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f37166c.moveToPosition(i10)) {
            if (view == null) {
                view = mo39465g(this.f37167d, this.f37166c, viewGroup);
            }
            mo39462d(view, this.f37167d, this.f37166c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    /* JADX INFO: renamed from: h */
    public void m39466h() {
        Cursor cursor;
        if (!this.f37165b || (cursor = this.f37166c) == null || cursor.isClosed()) {
            return;
        }
        this.f37164a = this.f37166c.requery();
    }

    /* JADX INFO: renamed from: i */
    public Cursor m39467i(Cursor cursor) {
        Cursor cursor2 = this.f37166c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.f37169f;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f37170g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f37166c = cursor;
        if (cursor == null) {
            this.f37168e = -1;
            this.f37164a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a aVar2 = this.f37169f;
        if (aVar2 != null) {
            cursor.registerContentObserver(aVar2);
        }
        DataSetObserver dataSetObserver2 = this.f37170g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f37168e = cursor.getColumnIndexOrThrow("_id");
        this.f37164a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
