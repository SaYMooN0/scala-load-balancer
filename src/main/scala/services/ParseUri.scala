package services

import errors.parsing.InvalidUri
import org.http4s.Uri
import cats.syntax.either.*


trait ParseUri {
  def apply(uri: String): Either[InvalidUri, Uri]

}

object ParseUri {
  object Impl extends ParseUri {
    override def apply(uri: String): Either[InvalidUri, Uri] = {
      Uri
        .fromString(uri)
        .leftMap(_ => InvalidUri(uri))
    }
  }
}
