package edu.cnm.deepdive.chat.client.viewmodel

import android.app.Activity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.cnm.deepdive.chat.client.model.domain.User
import edu.cnm.deepdive.chat.client.service.UserService
import jakarta.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val userService: UserService) : ViewModel() {

    val user: LiveData<User?>
        field: MutableLiveData<User?> = MutableLiveData(null)
    val throwable: LiveData<Throwable?>
        field: MutableLiveData<Throwable?> = MutableLiveData(null)

    /**
     * Initiates sign-in process declared by [UserService]. If successful, the resulting
     * [User] is published via [user]; otherwise, any [Throwable] is logged and published via
     * [throwable].
     *
     * @param activity host activity required by authentication provider.
     */
    fun signIn(activity: Activity) {
        TODO("Not yet implemented")
    }

    /**
     * Initiates sign-out process declared by [UserService]. On completion (successful or not),
     * [user] will hold a value of `null`; any [Throwable] will be logged and exposed via
     * [throwable].
     */
    fun signOut() {
        TODO("Not not implemented")
    }

    /**
     * Uses [Log.e][android.util.Log] to log [throwable], and then exposes [throwable] via the
     * [throwable] property.
     *
     * @param throwable [Throwable] produced by a sign-in or sign-out operation.
     */
    private fun postThrowable(throwable: Throwable): Void? {
        TODO("Not yet implemented")
    }

}