package com.blackmamba.mobilecomponentslabteana.roomdb;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Insert;

import java.util.List;

@Dao
public interface NoteDao {
    @Query("SELECT * FROM Note")
    List<Note> getAll();
    @Insert void insert(Note n);
}


