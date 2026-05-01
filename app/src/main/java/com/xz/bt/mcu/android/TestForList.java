package com.xz.bt.mcu.android;

import android.util.Log;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TestForList implements Serializable {
    private static final String TAG = "TestForList";
    List<TestForItem> items = new ArrayList<>();

    public TestForList ()
    {
        items.add(new TestForItem("a"));
        items.add(new TestForItem("b"));
    }
    public void log()
    {
        for(TestForItem item:items)
            Log.w(TAG, "log: "+item.name);
    }
}
