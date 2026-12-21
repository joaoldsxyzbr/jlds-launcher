package br.joaoldsxyz.jldslauncher

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.joaoldsxyz.jldslauncher.core.HomeItemType
import br.joaoldsxyz.jldslauncher.data.FolderAppEntity
import br.joaoldsxyz.jldslauncher.data.FolderEntity
import br.joaoldsxyz.jldslauncher.data.HomeItemEntity
import br.joaoldsxyz.jldslauncher.data.LauncherDatabase
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LauncherDatabaseTest {

    private lateinit var database: LauncherDatabase

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        database = Room.inMemoryDatabaseBuilder(context, LauncherDatabase::class.java).build()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun deve_persistir_pasta_e_apps() = runTest {
        val dao = database.launcherDao()
        dao.upsertFolder(FolderEntity(id = "folder-1", name = "Social"))
        dao.upsertHomeItem(
            HomeItemEntity(
                id = "folder-1",
                type = HomeItemType.FOLDER.name,
                position = 0,
                isDock = false
            )
        )
        dao.upsertFolderApp(
            FolderAppEntity(folderId = "folder-1", appId = "pkg/.Main", position = 0)
        )

        assertEquals("Social", dao.folder("folder-1")?.name)
        assertEquals(listOf("pkg/.Main"), dao.folderApps("folder-1").map { it.appId })
        assertEquals(1, dao.homeItems().size)
    }

    @Test
    fun deve_remover_pasta_e_dependencias() = runTest {
        val dao = database.launcherDao()
        dao.upsertFolder(FolderEntity(id = "folder-1", name = "Social"))
        dao.upsertHomeItem(
            HomeItemEntity(
                id = "folder-1",
                type = HomeItemType.FOLDER.name,
                position = 0,
                isDock = false
            )
        )
        dao.upsertFolderApp(
            FolderAppEntity(folderId = "folder-1", appId = "pkg/.Main", position = 0)
        )

        dao.deleteFolderCompletely("folder-1")

        assertNull(dao.folder("folder-1"))
        assertTrue(dao.folderApps("folder-1").isEmpty())
        assertTrue(dao.homeItems().isEmpty())
    }
}
