/* * AllBinary Open License Version 1 * Copyright (c) 2011 AllBinary *  * By agreeing to this license you and any business entity you represent are * legally bound to the AllBinary Open License Version 1 legal agreement. *  * You may obtain the AllBinary Open License Version 1 legal agreement from * AllBinary or the root directory of AllBinary's AllBinary Platform repository. *  * Created By: Travis Berthelot *  */
/* Generated Code Do Not Modify */
package admin.taghelpers

import _root_.java.util.HashMap
import _root_.javax.servlet.http.HttpServletRequest
import _root_.javax.servlet.jsp.PageContext
import _root_.org.allbinary.business.installer.Portion
import _root_.org.allbinary.business.user.UserData
import _root_.org.allbinary.business.user.address.StreetAddress
import _root_.org.allbinary.data.tables.user.address.billing.BillingAddressesEntity
import _root_.org.allbinary.data.tables.user.address.billing.BillingAddressesEntityFactory
import _root_.org.allbinary.data.tables.user.address.shipping.ShippingAddressesEntityFactory
import _root_.org.allbinary.logic.communication.http.request.session.WeblisketSession
import _root_.org.allbinary.logic.communication.http.request.session.WeblisketSessionData
import _root_.org.allbinary.logic.communication.log.LogUtil
import _root_.org.allbinary.logic.communication.sql.AbSqlTableUtil
import _root_.org.allbinary.logic.string.StringUtil
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypeFactory
import _root_.org.allbinary.logic.communication.log.config.`type`.LogConfigTypes

class BillingAddressHelper(param_hashMap : HashMap[Object, Object], param_pageContext : PageContext) extends Table {

    val logUtil : LogUtil = LogUtil.getInstance()

    val stringUtil : StringUtil = StringUtil.getInstance()

    private var weblisketSession : WeblisketSession = scala.compiletime.uninitialized

    private var request : HttpServletRequest = scala.compiletime.uninitialized

    private var userName : String = scala.compiletime.uninitialized

    private var streetAddress : StreetAddress = scala.compiletime.uninitialized

    private var portion : Portion = scala.compiletime.uninitialized

    //Constructor
    {
        val hashMap : HashMap[Object, Object] = param_hashMap
        val pageContext : PageContext = param_pageContext
        this.request = pageContext.getRequest().asInstanceOf[HttpServletRequest]
        this.weblisketSession = new WeblisketSession(hashMap, pageContext)
        this.portion = new Portion(hashMap)
        this.getAddressForm()
    }

    private def getAddressForm() : Unit = {
        this.userName = this.request.getParameter(UserData.USERNAME)
        if (this.userName == null) {
            this.userName = this.request.getParameter(WeblisketSessionData.REMOVABLEUSERNAME)
        }
        this.streetAddress = new StreetAddress(this.request)
    }

    override def drop() : String = {
        try {
            var success : String = new BillingAddressesEntity(this.stringUtil.EMPTY_STRING).drop()
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, this.commonStrings.DROP)
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed to drop Admin table"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, this.commonStrings.DROP, e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def create() : String = {
        try {
            var success : String = new BillingAddressesEntity(this.stringUtil.EMPTY_STRING).createTable()
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "create()")
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed to create user table"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "create()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def restore() : String = {
        try {
            val success : String = "Restore Successful"
            val billingAddressesEntity : BillingAddressesEntity = new BillingAddressesEntity(StringUtil.getInstance().EMPTY_STRING)
            val result : String = AbSqlTableUtil.getInstance().restoreTable(billingAddressesEntity, this.portion)
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "restore()")
            }
            return result
        } catch {
            case e : Exception => {
                var error : String = "Failed to restore backup"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "restore()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def backup() : String = {
        try {
            val success : String = "Backup Successful"
            val result : String = AbSqlTableUtil.getInstance().backupTable(new BillingAddressesEntity(StringUtil.getInstance().EMPTY_STRING))
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "backup()")
            }
            return result
        } catch {
            case e : Exception => {
                var error : String = "Failed to make backup"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "backup()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def insert() : String = {
        try {
            var success : String = "Successfully Added Billing Address"
            BillingAddressesEntityFactory.getInstance().getInstance(this.weblisketSession.getUserName()).add(this.streetAddress)
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "add()")
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed to add Billing Address"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "add()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def update() : String = {
        try {
            var success : String = "Successfully Updated Billing Address"
            BillingAddressesEntityFactory.getInstance().getInstance(this.weblisketSession.getUserName()).update(this.streetAddress)
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF("Successfull update of a user Billing Address table", this, "update()")
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed update of a User Billing Address Table"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "update()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    private def setToShippingAddress() : String = {
        try {
            var shippingAddressesEntityFactory : ShippingAddressesEntityFactory = ShippingAddressesEntityFactory.getInstance()
            var streetAddress : StreetAddress = shippingAddressesEntityFactory.getInstance(this.weblisketSession.getUserName()).getDefault()
            if (streetAddress != null) {
                shippingAddressesEntityFactory.getInstance(this.weblisketSession.getUserName()).add(streetAddress)
            } else {
                return "No Shipping Address"
            }
            return StringUtil.getInstance().EMPTY_STRING
        } catch {
            case e : Exception => {
                var error : String = "Failed to Set Billing address to Shipping Address"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "setToShippingAddress()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    override def delete() : String = {
        try {
            var success : String = "Successfully Removed Billing Address"
            BillingAddressesEntityFactory.getInstance().getInstance(this.weblisketSession.getUserName()).remove(new Integer(this.streetAddress.getId()))
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "delete()")
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed to remove Billing Address"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "delete()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

    def set() : String = {
        try {
            var success : String = "Successfully Set Billing Address"
            BillingAddressesEntityFactory.getInstance().getInstance(this.weblisketSession.getUserName()).setDefault(this.streetAddress.getId())
            if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGS)) {
                this.logUtil.putF(success, this, "set()")
            }
            return success
        } catch {
            case e : Exception => {
                var error : String = "Failed to set billing Address"
                if (LogConfigTypes.LOGGING.contains(LogConfigTypeFactory.getInstance().SQLTAGSERROR)) {
                    this.logUtil.put(this.commonStrings.EXCEPTION, this, "set()", e)
                }
                return error
            }
        }
        throw new IllegalStateException()
    }

}

object BillingAddressHelper {
}


